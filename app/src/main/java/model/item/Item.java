package model.item;

import java.util.Objects;
import model.member.Member;

/**
 * Represents an item in the system with associated attributes such as ID, name,
 * category, description, cost per day, and ownership.
 * 
 * <p>
 * This class provides functionality to create an item, retrieve item
 * attributes, and compare item instances based on their unique identifiers.
 * </p>
 *
 * <p>
 * Each item is uniquely identified by its ID, and equality checks are performed
 * based on this ID. The class also implements hash code generation based on the
 * ID, making it suitable for use in collections such as hash tables.
 * </p>
 */
public class Item {
  private String id;
  private String name;
  private ItemCategory category;
  private String description;
  private int creationDay;
  private int costPerDay;
  private Member owner;

  /**
   * Constructs a new {@link Item} with the specified details.
   *
   * @param id          the unique identifier for the item.
   * @param name        the name of the item.
   * @param category    the category of the item.
   * @param description a brief description of the item.
   * @param creationDay the day the item was created.
   * @param costPerDay  the cost per day for borrowing the item.
   * @param owner       the owner of the item.
   */
  public Item(String id, String name, ItemCategory category, String description, int creationDay, int costPerDay,
      Member owner) {
    setId(id);
    setName(name);
    setCategory(category);
    setDescription(description);
    setCreationDay(creationDay);
    setCostPerDay(costPerDay);
    setOwner(owner);
  }

  /**
   * Constructs a new {@link Item} as a copy of the specified {@link Item}
   * instance.
   *
   * @param other the {@link Item} instance to copy from.
   */
  public Item(Item other) {
    setId(other.getId());
    setName(other.getName());
    setCategory(other.getCategory());
    setDescription(other.getDescription());
    setCreationDay(other.getCreationDay());
    setCostPerDay(other.getCostPerDay());
    setOwner(other.getOwner());
  }

  /**
   * {@inheritDoc}
   * 
   * <p>
   * This method compares this {@link Item} object to the specified object for
   * equality.
   * It checks whether the specified object is an instance of the {@link Item}
   * class and compares their unique identifiers to determine if they are equal.
   * </p>
   */
  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }

    if (object == null || getClass() != object.getClass()) {
      return false;
    }

    Item item = (Item) object;
    return getId().equals(item.getId());
  }

  /**
   * {@inheritDoc}
   *
   * <p>
   * This method returns a hash code value for this {@link Item} object.
   * The hash code is computed based on the unique identifier of the {@link Item}.
   * </p>
   */
  @Override
  public int hashCode() {
    return Objects.hash(getId());
  }

  // Getters and setters

  private String setId(String id) {
    return this.id = id;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  protected void setName(String name) {
    this.name = name;
  }

  public ItemCategory getCategory() {
    return category;
  }

  protected void setCategory(ItemCategory category) {
    this.category = category;
  }

  public String getDescription() {
    return description;
  }

  protected void setDescription(String description) {
    this.description = description;
  }

  public int getCreationDay() {
    return creationDay;
  }

  protected void setCreationDay(int creationDay) {
    this.creationDay = creationDay;
  }

  public int getCostPerDay() {
    return costPerDay;
  }

  protected void setCostPerDay(int costPerDay) {
    this.costPerDay = costPerDay;
  }

  public Member getOwner() {
    return new Member(owner);
  }

  protected void setOwner(Member owner) {
    this.owner = owner;
  }
}
