/**
 * Exception thrown when the stack reaches its maximum capacity.
 */
public class StackFullException extends RuntimeException {
    public StackFullException(String message) {
        super(message);
    }
}