SELECT department, COUNT(*) AS total_students
FROM Student
GROUP BY department
HAVING COUNT(*) > 1;

SELECT MAX(age) AS oldest_student FROM Student;
