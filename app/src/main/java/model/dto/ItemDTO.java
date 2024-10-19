package model.dto;

/**
 * Data Transfer Object (DTO) for items.
 * 
 * <p>
 * This DTO is used to transfer relevant information about an item, such as its
 * name, description, and cost per day.
 * </p>
 */
public class ItemDTO {
    private String id;
    private String name;
    private String description;
    private int costPerDay;

    /**
     * Default constructor for creating a blank ItemDTO.
     */
    public ItemDTO() {}

    /**
     * Constructor for creating an ItemDTO with all fields.
     * 
     * @param id          the item's unique ID.
     * @param name        the name of the item.
     * @param description a short description of the item.
     * @param costPerDay  the cost per day to borrow the item.
     */
    public ItemDTO(String id, String name, String description, int costPerDay) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.costPerDay = costPerDay;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCostPerDay() {
        return costPerDay;
    }

    public void setCostPerDay(int costPerDay) {
        this.costPerDay = costPerDay;
    }

    /**
     * Returns a string representation of the object for debugging purposes.
     * This method should not be used for formatting or displaying data in the view.
     */
    @Override
    public String toString() {
        return "ItemDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", costPerDay=" + costPerDay +
                '}';
    }
}
