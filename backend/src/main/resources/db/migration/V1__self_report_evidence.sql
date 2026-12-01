CREATE TABLE benefit_assessments (
 id uuid PRIMARY KEY, institution_id uuid NOT NULL, feedback_id uuid NOT NULL,
 solution_version bigint NOT NULL, invited_at timestamp with time zone, answered_at timestamp with time zone,
 rating_status varchar(24) NOT NULL, score integer, closure_decision varchar(24) NOT NULL,
 method varchar(40) NOT NULL, scale varchar(80) NOT NULL,
 CHECK ((rating_status='RESPONDED' AND score IS NOT NULL AND score BETWEEN 1 AND 10) OR (rating_status IN ('INVITED','DECLINED','NOT_APPLICABLE') AND score IS NULL))
);
CREATE TABLE evidence_receipts (id uuid PRIMARY KEY, fingerprint varchar(64) NOT NULL, assessment_id uuid NOT NULL REFERENCES benefit_assessments(id), received_at timestamp with time zone NOT NULL);
