package model.exceptions;

/**
 * Exception thrown when a requested member is not found in the system.
 */
public class MemberNotFoundException extends RuntimeException {

    /**
     * Constructs a new {@link MemberNotFoundException} with the specified detail message.
     *
     * @param message the detail message.
     */
    public MemberNotFoundException(String message) {
        super(message);
    }
}
