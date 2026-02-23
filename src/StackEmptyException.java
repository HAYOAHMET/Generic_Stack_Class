/**
 * Exception thrown when accessing an empty stack.
 */
public class StackEmptyException extends RuntimeException {
    public StackEmptyException(String message) {
        super(message);
    }
}