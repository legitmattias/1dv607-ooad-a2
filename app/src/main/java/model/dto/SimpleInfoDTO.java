package model.dto;

/**
 * Data Transfer Object (DTO) for simple member information.
 * 
 * <p>
 * This DTO is used to transfer basic information about a member, such as their
 * name, email, and number of owned items.
 * </p>
 */
public class SimpleInfoDTO {
    private String id;
    private String name;
    private String email;
    private int numberOfItems;

    /**
     * Default constructor for creating a blank SimpleInfoDTO.
     */
    public SimpleInfoDTO() {}

    /**
     * Constructor for creating a SimpleInfoDTO with all fields.
     * 
     * @param id            the member's unique ID.
     * @param name          the member's name.
     * @param email         the member's email.
     * @param numberOfItems the number of items the member owns.
     */
    public SimpleInfoDTO(String id, String name, String email, int numberOfItems) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.numberOfItems = numberOfItems;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumberOfItems() {
        return numberOfItems;
    }

    public void setNumberOfItems(int numberOfItems) {
        this.numberOfItems = numberOfItems;
    }

    /**
     * Returns a string representation of the object for debugging purposes.
     * This method should not be used for formatting or displaying data in the view.
     */
    @Override
    public String toString() {
        return "SimpleInfoDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", numberOfItems=" + numberOfItems +
                '}';
    }
}
