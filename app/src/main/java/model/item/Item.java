package model.item;

import model.member.Member;

public class Item {
  private String id;
  private String name;
  private ItemCategory category;
  private String description;
  private int creationDay;
  private int costPerDay;
  private Member owner;

  // Regular constructor for creating a new Item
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

  // Constructor for copying another Item
  public Item(Item other) {
    setId(other.id);
    setName(other.name);
    setCategory(other.category);
    setDescription(other.description);
    setCreationDay(other.creationDay);
    setCostPerDay(other.costPerDay);
    setOwner(other.owner);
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
