CREATE OR REPLACE VIEW IT_Students AS
SELECT student_id, name, email
FROM Student
WHERE department = 'IT';

SELECT * FROM IT_Students;
