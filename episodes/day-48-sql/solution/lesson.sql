DROP TABLE IF EXISTS course_sql_applications;
CREATE TABLE course_sql_applications (
 name TEXT PRIMARY KEY,
 environment TEXT NOT NULL CHECK (environment IN ('DEV','QA','STG','PROD')),
 total_replicas INTEGER NOT NULL CHECK (total_replicas > 0),
 healthy_replicas INTEGER NOT NULL CHECK (healthy_replicas BETWEEN 0 AND total_replicas)
);
INSERT INTO course_sql_applications VALUES ('booking-api','QA',20,19),('payment-api','DEV',20,17);
UPDATE course_sql_applications SET healthy_replicas=18 WHERE name='payment-api';
SELECT name,environment,total_replicas,healthy_replicas FROM course_sql_applications WHERE environment='QA' ORDER BY name;
