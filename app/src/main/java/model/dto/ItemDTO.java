package model.dto;

import model.item.ItemCategory;
import model.dto.ContractDTO;

public class ItemDTO {
  private String id;
  private String name;
  private ItemCategory category;
  private String description;
  private int creationDay;
  private int costPerDay;
  private ContractDTO activeContract;

  /**
   * Constructor to create a new {@link ItemDTO} instance.
   *
   * @param id          the unique identifier for the item.
   * @param name        the name of the item.
   * @param category    the {@link ItemCategory} of the item.
   * @param description the description of the item.
   * @param creationDay the day the item was created.
   * @param costPerDay  the cost per day to borrow the item.
   */
  public ItemDTO(String id, String name, ItemCategory category, String description, int creationDay, int costPerDay) {
    this.id = id;
    this.name = name;
    this.category = category;
    this.description = description;
    this.creationDay = creationDay;
    this.costPerDay = costPerDay;
  }

  // Getters
  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public ItemCategory getCategory() {
    return category;
  }

  public String getDescription() {
    return description;
  }

  public int getCreationDay() {
    return creationDay;
  }

  public int getCostPerDay() {
    return costPerDay;
  }

  public ContractDTO getActiveContract() {
    return activeContract;
  }

  // Setter for active contract
  public void setActiveContract(ContractDTO activeContract) {
    this.activeContract = activeContract;
  }

  /**
   * {@inheritDoc}
   * <p>
   * This method returns a string representation of the item for debugging
   * purposes, not intended for view display.
   * </p>
   */
  @Override
  public String toString() {
    return "ItemDTO{" +
        "id='" + id + '\'' +
        ", name='" + name + '\'' +
        ", category=" + category +
        ", description='" + description + '\'' +
        ", creationDay=" + creationDay +
        ", costPerDay=" + costPerDay +
        ", activeContract=" + activeContract +
        '}';
  }
}
