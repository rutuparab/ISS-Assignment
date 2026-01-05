DELIMITER //

CREATE TRIGGER prevent_duplicate_enrollment
BEFORE INSERT ON Enrollment
FOR EACH ROW
BEGIN
    IF EXISTS (
        SELECT 1 FROM Enrollment
        WHERE student_id = NEW.student_id
        AND course_id = NEW.course_id
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Student already enrolled in this course';
    END IF;
END //

DELIMITER ;
