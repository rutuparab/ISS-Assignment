DELIMITER //

CREATE PROCEDURE GetStudentsByAge(IN minAge INT)
BEGIN
    IF minAge < 18 THEN
        SET minAge = 18;
    END IF;

    SELECT * FROM Student WHERE age >= minAge;
END //

DELIMITER ;

CALL GetStudentsByAge(20);
