package org.hcc.nextresult;
import java.util.*;
import java.time.Instant;
import java.security.*;
import java.security.interfaces.RSAPublicKey;
import java.security.interfaces.RSAPrivateKey;
import com.nimbusds.jose.jwk.*;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import tools.jackson.databind.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.*;
import org.springframework.context.annotation.*;
import org.springframework.test.context.*;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Import(ApiTests.Tokens.class)
class ApiTests {
 static final String INSTITUTION="a5bbb209-9809-5982-b8a2-293ab3fd986b",ISSUER="https://identity.example.invalid/realms/test";
 static final RSAKey KEY=key();
 static RSAKey key(){try{var generator=KeyPairGenerator.getInstance("RSA");generator.initialize(2048);var pair=generator.generateKeyPair();return new RSAKey.Builder((RSAPublicKey)pair.getPublic()).privateKey((RSAPrivateKey)pair.getPrivate()).keyID("synthetic-key").build();}catch(Exception e){throw new IllegalStateException(e);}}
 @TestConfiguration static class Tokens {@Bean JwtDecoder jwtDecoder() throws Exception{var decoder=NimbusJwtDecoder.withPublicKey(KEY.toRSAPublicKey()).build();decoder.setJwtValidator(SecurityConfiguration.validators(ISSUER,"nextresult-api"));return decoder;}}
 @Autowired MockMvc mvc;@Autowired ObjectMapper json;@Autowired JdbcTemplate db;
 String token(String client,String scope,String...roles){var encoder=new NimbusJwtEncoder(new ImmutableJWKSet<>(new JWKSet(KEY)));var claims=JwtClaimsSet.builder().issuer(ISSUER).subject("synthetic-actor").audience(List.of("nextresult-api")).issuedAt(Instant.now()).expiresAt(Instant.now().plusSeconds(600)).claim("azp",client).claim("institution_id",scope).claim("realm_access",Map.of("roles",List.of(roles))).build();return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(SignatureAlgorithm.RS256).build(),claims)).getTokenValue();}
 @BeforeEach void clean(){db.update("delete from evidence_receipts");db.update("delete from benefit_assessments");}
 Map<String,Object> evidence(UUID assessment,boolean invitation){var data=new LinkedHashMap<String,Object>();data.put("eventId",UUID.randomUUID());data.put("type",invitation?"voice.closure_invited.v1":"voice.benefit_assessed.v1");data.put("institutionId",INSTITUTION);data.put("assessmentId",assessment);data.put("feedbackId",UUID.fromString("11111111-1111-4111-8111-111111111111"));data.put("solutionVersion",1);data.put("closureDecision",invitation?"REQUESTED":"CONFIRMED");data.put("ratingStatus",invitation?"INVITED":"RESPONDED");data.put("score",invitation?null:8);data.put("scale","NV-USEFULNESS-1-10-v1");data.put("method","HUMAN_SELF_REPORT");data.put("invitedAt","2026-12-01T12:00:00Z");data.put("answeredAt",invitation?null:"2026-12-01T13:00:00Z");return data;}
 String writer(){return token("nextvoice-result-writer",INSTITUTION,"nextresult.ingest");}
 void ingest(Map<String,Object> data,int expected)throws Exception{mvc.perform(post("/api/nextresult/assessments/events").header("Authorization","Bearer "+writer()).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(data))).andExpect(status().is(expected));}
 @Test void onlyDedicatedScopedProducerCanWriteEvidence()throws Exception{var data=evidence(UUID.randomUUID(),true);for(String denied:List.of(token("nextlife-web",INSTITUTION,"nextresult.ingest"),token("nextvoice-result-writer",UUID.randomUUID().toString(),"nextresult.ingest"),token("nextvoice-result-writer",INSTITUTION)))mvc.perform(post("/api/nextresult/assessments/events").header("Authorization","Bearer "+denied).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(data))).andExpect(status().isForbidden());mvc.perform(get("/api/nextresult/summary")).andExpect(status().isUnauthorized());}
 @Test void invitationAndResponseRemainOneAssessmentWithIdempotentReceipts()throws Exception{UUID id=UUID.randomUUID();var invited=evidence(id,true);var answered=evidence(id,false);ingest(invited,200);ingest(invited,200);ingest(answered,200);ingest(answered,200);assertEquals(1,db.queryForObject("select count(*) from benefit_assessments",Integer.class));assertEquals(2,db.queryForObject("select count(*) from evidence_receipts",Integer.class));assertEquals(8,db.queryForObject("select score from benefit_assessments",Integer.class));mvc.perform(get("/api/nextresult/summary").header("Authorization","Bearer "+token("nextlife-web",INSTITUTION,"nextresult.view"))).andExpect(status().isOk()).andExpect(jsonPath("$.independentlyVerified").value(false)).andExpect(jsonPath("$.counts.invitations").value(1));answered.put("score",9);ingest(answered,409);}
 @Test void missingInvalidOrProxyBenefitCannotBecomeValidScore()throws Exception{var data=evidence(UUID.randomUUID(),false);data.put("score",11);ingest(data,400);data.put("score",null);ingest(data,400);data.put("score",0);ingest(data,400);data.put("score",8);data.put("method","AI_GENERATED");ingest(data,403);}
 @Test void lateInvitationDoesNotEraseAnswerAndDeclinedIsNotZero()throws Exception{UUID id=UUID.randomUUID();var response=evidence(id,false);response.put("ratingStatus","DECLINED");response.put("score",null);ingest(response,200);ingest(evidence(id,true),200);assertEquals("DECLINED",db.queryForObject("select rating_status from benefit_assessments",String.class));assertNull(db.queryForObject("select score from benefit_assessments",Integer.class));}

 @Test void revisedAndWithdrawnScoresRespectMonotonicRevisionAndPrivacy()throws Exception{
  UUID id=UUID.randomUUID();var original=evidence(id,false);ingest(original,200);
  var revised=evidence(id,false);revised.put("type","voice.benefit_revised.v1");revised.put("revision",2);revised.put("score",9);ingest(revised,200);ingest(revised,200);
  var withdrawn=evidence(id,false);withdrawn.put("type","voice.benefit_withdrawn.v1");withdrawn.put("revision",3);withdrawn.put("ratingStatus","WITHDRAWN");withdrawn.put("score",null);ingest(withdrawn,200);
  var late=evidence(id,false);ingest(late,200);ingest(evidence(id,true),200);assertEquals("WITHDRAWN",db.queryForObject("select assessment_status from benefit_assessments",String.class));assertNull(db.queryForObject("select score from benefit_assessments",Integer.class));
  mvc.perform(get("/api/nextresult/summary").header("Authorization","Bearer "+token("nextlife-web",INSTITUTION,"nextresult.view"))).andExpect(status().isOk()).andExpect(jsonPath("$.counts.rated").value(0)).andExpect(jsonPath("$.counts.mean_score").isEmpty());
  var conflict=evidence(id,false);conflict.put("type","voice.benefit_revised.v1");conflict.put("revision",3);ingest(conflict,409);
  var restored=evidence(id,false);restored.put("type","voice.benefit_revised.v1");restored.put("revision",4);restored.put("score",7);ingest(restored,200);assertEquals(7,db.queryForObject("select score from benefit_assessments",Integer.class));
 }
 @Test void moduleResultsDoNotAttributeVoiceEvidenceToOtherModules()throws Exception{
  ingest(evidence(UUID.randomUUID(),false),200);String auth="Bearer "+token("nextlife-web",INSTITUTION,"nextresult.view");
  mvc.perform(get("/api/nextresult/modules/nextvoice/results").header("Authorization",auth)).andExpect(status().isOk()).andExpect(jsonPath("$.moduleId").value("nextvoice")).andExpect(jsonPath("$.availability").value("AVAILABLE")).andExpect(jsonPath("$.items.length()").value(1)).andExpect(jsonPath("$.independentlyVerified").value(false));
  mvc.perform(get("/api/nextresult/modules/nextai/results").header("Authorization",auth)).andExpect(status().isOk()).andExpect(jsonPath("$.moduleId").value("nextai")).andExpect(jsonPath("$.availability").value("NOT_CONNECTED")).andExpect(jsonPath("$.items.length()").value(0));
 }
 @Test void moduleResultsKeepRoleInstitutionAndInputBoundaries()throws Exception{
  mvc.perform(get("/api/nextresult/modules/nextvoice/results")).andExpect(status().isUnauthorized());
  mvc.perform(get("/api/nextresult/modules/nextvoice/results").header("Authorization","Bearer "+token("nextlife-web",INSTITUTION,"nextvoice.view"))).andExpect(status().isForbidden());
  mvc.perform(get("/api/nextresult/modules/nextvoice/results").header("Authorization","Bearer "+token("nextlife-web",UUID.randomUUID().toString(),"nextresult.view"))).andExpect(status().isForbidden());
  String auth="Bearer "+token("nextlife-web",INSTITUTION,"nextresult.view");
  mvc.perform(get("/api/nextresult/modules/nextvoice/results?page=-1").header("Authorization",auth)).andExpect(status().isBadRequest());
  mvc.perform(get("/api/nextresult/modules/not-a-module/results").header("Authorization",auth)).andExpect(status().isBadRequest());
 }

}
