// Concepts Covered:
// Exception Hierarchy, Custom Exception,
// throw vs throws, try-catch-finally

class InvalidMarksException extends Exception {
    InvalidMarksException(String msg) {
        super(msg);
    }
}

public class ExceptionHandlingDemo {

    static void validate(int marks) throws InvalidMarksException {
        if (marks < 0)
            throw new InvalidMarksException("Marks cannot be negative");
    }

    public static void main(String[] args) {
        try {
            validate(-10);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
