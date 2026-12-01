package org.hcc.nextresult;
import java.sql.DriverManager;
import java.util.UUID;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AssessmentMigrationTests {
 @Test void migrationKeepsLegacyScoresAndReceipts()throws Exception{
  String url="jdbc:h2:mem:legacy_result_"+UUID.randomUUID()+";MODE=PostgreSQL;DB_CLOSE_DELAY=-1";
  Flyway.configure().dataSource(url,"sa","").locations("classpath:db/migration").target("1").load().migrate();UUID id=UUID.randomUUID();
  try(var c=DriverManager.getConnection(url,"sa","");var q=c.createStatement()){
   q.executeUpdate("insert into benefit_assessments(id,institution_id,feedback_id,solution_version,invited_at,answered_at,rating_status,score,closure_decision,method,scale) values('"+id+"','"+UUID.randomUUID()+"','"+UUID.randomUUID()+"',1,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP,'RESPONDED',8,'CONFIRMED','HUMAN_SELF_REPORT','NV-USEFULNESS-1-10-v1')");
   q.executeUpdate("insert into evidence_receipts(id,fingerprint,assessment_id,received_at) values('"+UUID.randomUUID()+"','"+"a".repeat(64)+"','"+id+"',CURRENT_TIMESTAMP)");
  }
  Flyway.configure().dataSource(url,"sa","").locations("classpath:db/migration").load().migrate();
  try(var c=DriverManager.getConnection(url,"sa","");var q=c.createStatement();var r=q.executeQuery("select score,assessment_status,assessment_revision,(select count(*) from evidence_receipts) as receipts from benefit_assessments")){assertTrue(r.next());assertEquals(8,r.getInt(1));assertEquals("RESPONDED",r.getString(2));assertEquals(1,r.getLong(3));assertEquals(1,r.getInt(4));}
 }
}
