package model.item;

import model.utils.IdGenerator;
import model.member.Member;

/**
 * Factory class responsible for creating instances of {@link Item}.
 *
 * <p>
 * This class abstracts the creation of {@link Item} objects, ensuring that each
 * item
 * is assigned a unique identifier using the {@link IdGenerator}. The factory
 * pattern
 * allows for flexibility in item creation, decoupling the instantiation logic
 * from
 * other classes and centralizing item creation in one place.
 * </p>
 */
public class ItemFactory {
  private IdGenerator idGenerator;

  /**
   * Constructs an {@link ItemFactory} instance with the specified
   * {@link IdGenerator}.
   *
   * @param idGenerator the {@link IdGenerator} used to generate unique
   *                    identifiers for items.
   */
  public ItemFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  /**
   * Creates a new {@link Item} with the provided attributes.
   *
   * <p>
   * This method generates a unique ID for the item using the {@link IdGenerator}
   * and
   * constructs an {@link Item} with the specified name, category, description,
   * creation day,
   * cost per day, and owner.
   * </p>
   *
   * @param name        the name of the item.
   * @param category    the {@link ItemCategory} to which the item belongs.
   * @param description a brief description of the item.
   * @param creationDay the day the item was created.
   * @param costPerDay  the cost per day to borrow the item.
   * @param owner       the {@link Member} who owns the item.
   * @return the newly created {@link Item} instance.
   */
  public Item createItem(String name, ItemCategory category, String description, int creationDay, int costPerDay,
      Member owner) {
    String id = idGenerator.generateId();
    return new Item(id, name, category, description, creationDay, costPerDay, owner);
  }
}
