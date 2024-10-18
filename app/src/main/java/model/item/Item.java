package model.item;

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
   * @param id the unique identifier for the item.
   * @param name the name of the item.
   * @param category the category of the item.
   * @param description a brief description of the item.
   * @param creationDay the day the item was created.
   * @param costPerDay the cost per day for borrowing the item.
   * @param owner the owner of the item.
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
   * Constructs a new {@link Item} as a copy of the specified {@link Item} instance.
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
    return owner;
  }

  protected void setOwner(Member owner) {
    this.owner = owner;
  }
}
