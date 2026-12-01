ALTER TABLE benefit_assessments ADD COLUMN assessment_revision bigint NOT NULL DEFAULT 0;
UPDATE benefit_assessments SET assessment_revision=1 WHERE answered_at IS NOT NULL;
ALTER TABLE benefit_assessments ADD COLUMN assessment_status varchar(24) NOT NULL DEFAULT 'INVITED';
UPDATE benefit_assessments SET assessment_status=rating_status;
ALTER TABLE benefit_assessments ADD CONSTRAINT result_assessment_status CHECK(assessment_status IN ('INVITED','RESPONDED','DECLINED','NOT_APPLICABLE','WITHDRAWN'));
