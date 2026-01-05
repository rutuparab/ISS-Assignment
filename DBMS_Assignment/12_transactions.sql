START TRANSACTION;

UPDATE Student
SET age = age + 1
WHERE student_id = 1;

SAVEPOINT age_update;

UPDATE Student
SET age = -5
WHERE student_id = 2;

ROLLBACK TO age_update;

COMMIT;
