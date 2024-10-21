package model.exceptions;

/**
 * Exception thrown when a requested member is not found in the system.
 */
public class InvalidDayException extends RuntimeException {

    /**
     * Constructs a new {@link InvalidDayException} with the specified detail message.
     *
     * @param message the detail message.
     */
    public InvalidDayException(String message) {
        super(message);
    }
}
