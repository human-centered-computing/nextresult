package org.hcc.nextresult;
import java.util.*;
import java.time.*;
import java.security.MessageDigest;
import tools.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/nextresult")
class ResultApi {
 record Evidence(@NotNull UUID eventId,@NotBlank String type,@NotNull UUID institutionId,@NotNull UUID assessmentId,@NotNull UUID feedbackId,@Min(0) long solutionVersion,@NotBlank String closureDecision,@NotBlank String ratingStatus,@Min(1) @Max(10) Integer score,@NotBlank String scale,@NotBlank String method,@Size(max=60) String invitedAt,@Size(max=60) String answeredAt,@Min(0) long revision){}
 private final JdbcTemplate db;private final Access access;private final TransactionTemplate tx;private final ObjectMapper json;
 ResultApi(JdbcTemplate db,Access access,TransactionTemplate tx,ObjectMapper json){this.db=db;this.access=access;this.tx=tx;this.json=json;}
 @PostMapping("/assessments/events") ResponseEntity<?> ingest(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody Evidence e){access.require(jwt,"ingest");if(!"nextvoice-result-writer".equals(jwt.getClaimAsString("azp"))||!access.institution.equals(e.institutionId())||!"NV-USEFULNESS-1-10-v1".equals(e.scale())||!"HUMAN_SELF_REPORT".equals(e.method()))throw error(HttpStatus.FORBIDDEN);
  boolean invitation=e.type().equals("voice.closure_invited.v1"),revised=e.type().equals("voice.benefit_revised.v1"),withdrawn=e.type().equals("voice.benefit_withdrawn.v1");
  if(!invitation&&!revised&&!withdrawn&&!e.type().equals("voice.benefit_assessed.v1"))throw error(HttpStatus.BAD_REQUEST);
  if((revised||withdrawn)&&e.revision()<2)throw error(HttpStatus.BAD_REQUEST);if(withdrawn!=e.ratingStatus().equals("WITHDRAWN"))throw error(HttpStatus.BAD_REQUEST);
  long revision=invitation?0:e.revision()==0?1:e.revision();String legacyStatus=withdrawn?"DECLINED":e.ratingStatus();
  if(invitation?(!e.ratingStatus().equals("INVITED")||!e.closureDecision().equals("REQUESTED")||e.score()!=null||e.answeredAt()!=null||e.invitedAt()==null):(!Set.of("RESPONDED","DECLINED","NOT_APPLICABLE","WITHDRAWN").contains(e.ratingStatus())||!Set.of("CONFIRMED","REJECTED").contains(e.closureDecision())||e.answeredAt()==null||(e.ratingStatus().equals("RESPONDED")?e.score()==null:e.score()!=null)))throw error(HttpStatus.BAD_REQUEST);
  Object invited=timestamp(e.invitedAt()),answered=timestamp(e.answeredAt());String fingerprint=hash(e);
  try{tx.executeWithoutResult(status->{var receipt=db.queryForList("select fingerprint from evidence_receipts where id=?",e.eventId());if(!receipt.isEmpty()){if(!fingerprint.equals(receipt.getFirst().get("fingerprint")))throw error(HttpStatus.CONFLICT);return;}
   var previous=db.queryForList("select * from benefit_assessments where id=? for update",e.assessmentId());
   if(previous.isEmpty())db.update("insert into benefit_assessments(id,institution_id,feedback_id,solution_version,invited_at,answered_at,rating_status,score,closure_decision,method,scale,assessment_revision,assessment_status) values(?,?,?,?,?,?,?,?,?,?,?,?,?)",e.assessmentId(),e.institutionId(),e.feedbackId(),e.solutionVersion(),invited,answered,legacyStatus,e.score(),e.closureDecision(),e.method(),e.scale(),revision,e.ratingStatus());
   else{var p=previous.getFirst();if(!p.get("institution_id").toString().equals(e.institutionId().toString())||!p.get("feedback_id").toString().equals(e.feedbackId().toString())||((Number)p.get("solution_version")).longValue()!=e.solutionVersion())throw error(HttpStatus.CONFLICT);
    if(invitation)db.update("update benefit_assessments set invited_at=coalesce(invited_at,?) where id=?",invited,e.assessmentId());
    else{long previousRevision=((Number)p.get("assessment_revision")).longValue();if(revision==previousRevision)throw error(HttpStatus.CONFLICT);if(revision>previousRevision)db.update("update benefit_assessments set answered_at=?,rating_status=?,score=?,closure_decision=?,assessment_revision=?,assessment_status=? where id=?",answered,legacyStatus,e.score(),e.closureDecision(),revision,e.ratingStatus(),e.assessmentId());}}
   db.update("insert into evidence_receipts(id,fingerprint,assessment_id,received_at) values(?,?,?,?)",e.eventId(),fingerprint,e.assessmentId(),java.sql.Timestamp.from(Instant.now()));});}
  catch(DataIntegrityViolationException error){throw error(HttpStatus.CONFLICT);}return ok(Map.of("accepted",true,"eventId",e.eventId()));
 }
 @GetMapping("/assessments") ResponseEntity<?> list(@AuthenticationPrincipal Jwt jwt,@RequestParam(defaultValue="0") int page){access.require(jwt,"view");if(page<0||page>100000)throw error(HttpStatus.BAD_REQUEST);return ok(db.queryForList("select id,feedback_id,solution_version,invited_at,answered_at,assessment_status as rating_status,score,closure_decision,method,scale,assessment_revision as revision from benefit_assessments where institution_id=? order by coalesce(answered_at,invited_at) desc,id limit 50 offset ?",access.institution,page*50));}
 @GetMapping("/summary") ResponseEntity<?> summary(@AuthenticationPrincipal Jwt jwt){access.require(jwt,"view");var counts=db.queryForMap("select count(*) as invitations,count(answered_at) as answered,count(score) as rated,avg(score) as mean_score from benefit_assessments where institution_id=? and assessment_status<>'WITHDRAWN'",access.institution);var result=new LinkedHashMap<String,Object>();result.put("evidenceLevel","SELF_REPORTED_USEFULNESS");result.put("counts",counts);result.put("distribution",db.queryForList("select score,count(*) as count from benefit_assessments where institution_id=? and assessment_status<>'WITHDRAWN' and score is not null group by score order by score",access.institution));result.put("statuses",db.queryForList("select assessment_status as rating_status,count(*) as count from benefit_assessments where institution_id=? group by assessment_status",access.institution));result.put("independentlyVerified",false);return ok(result);}
 /** The current ingestion contract accepts only NextVoice events. Never assign these to another module. */
 @GetMapping("/modules/{moduleId}/results") ResponseEntity<?> moduleResults(@AuthenticationPrincipal Jwt jwt,@PathVariable String moduleId,@RequestParam(defaultValue="0") int page){
  access.require(jwt,"view");if(!moduleId.matches("next[a-z0-9]{1,60}")||page<0||page>100000)throw error(HttpStatus.BAD_REQUEST);
  boolean connected=Set.of("nextvoice","nextvoicecenter","nextvoiceresponse").contains(moduleId);
  var result=new LinkedHashMap<String,Object>();result.put("moduleId",moduleId);result.put("sourceModuleId",connected?"nextvoice":null);
  result.put("availability",connected?"AVAILABLE":"NOT_CONNECTED");result.put("evidenceLevel",connected?"SELF_REPORTED_USEFULNESS":"NOT_ASSESSED");result.put("independentlyVerified",false);
  // Narrative impact/baseline is not captured by the current NextVoice rating contract.
  result.put("baseline",null);result.put("expectedBenefit",null);result.put("observedChange",null);result.put("page",page);
  result.put("items",connected?db.queryForList("select id,feedback_id,solution_version,invited_at,answered_at,assessment_status as rating_status,score,closure_decision,method,scale,assessment_revision as revision from benefit_assessments where institution_id=? order by coalesce(answered_at,invited_at) desc,id limit 50 offset ?",access.institution,page*50):List.of());
  return ok(result);
 }
 private static Object timestamp(String value){if(value==null)return null;try{return java.sql.Timestamp.from(Instant.parse(value));}catch(Exception error){throw error(HttpStatus.BAD_REQUEST);}}
 private String hash(Object value){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(canonical(value)));}catch(Exception error){throw new IllegalStateException(error);}}
 private byte[] canonical(Object value)throws Exception{var node=json.valueToTree(value);if(value instanceof Evidence e&&e.revision()==0)((tools.jackson.databind.node.ObjectNode)node).remove("revision");return json.writeValueAsBytes(node);}
 private static ResponseStatusException error(HttpStatus status){return new ResponseStatusException(status,"result_evidence_rejected");}
 private static ResponseEntity<?> ok(Object value){return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(value);}
}
