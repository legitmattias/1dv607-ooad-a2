package model.item;

public class Item {
  private final String id;
  private String name;
  private ItemCategory category;
  private String description;
  private int creationDay;
  private int costPerDay;
  private Member owner;

  // Regular constructor for creating a new Item
  public Item(String id, String name, ItemCategory category, String description, int creationDay, int costPerDay,
      Member owner) {
    this.id = id;
    this.name = name;
    this.category = category;
    this.description = description;
    this.creationDay = creationDay;
    this.costPerDay = costPerDay;
    this.owner = owner;
  }

  // Constructor for copying another Item
  public Item(Item other) {
    this.id = other.id;
    this.name = other.name;
    this.category = other.category;
    this.description = other.description;
    this.creationDay = other.creationDay;
    this.costPerDay = other.costPerDay;
    this.owner = other.owner;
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
