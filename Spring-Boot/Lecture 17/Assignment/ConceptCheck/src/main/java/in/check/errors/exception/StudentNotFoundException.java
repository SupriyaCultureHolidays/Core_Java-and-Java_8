package in.check.errors.exception;

// কেন RuntimeException? — ধাপ ৫-এ নিজে দেখবে
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(String message) {
        // TODO ২
        super(message);
    }
}
