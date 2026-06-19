package exception;

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
        // مثال: "Plate number must be 3-10 alphanumeric characters"
    }
}
