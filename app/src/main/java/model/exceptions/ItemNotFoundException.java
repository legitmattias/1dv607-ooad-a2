package model.exceptions;

/**
 * Exception thrown when a requested item is not found in the system.
 */
public class ItemNotFoundException extends RuntimeException {

  /**
   * Constructs a new {@link ItemNotFoundException} with the specified detail
   * message.
   */
  public ItemNotFoundException() {
    super("Item not found.");
  }
}
