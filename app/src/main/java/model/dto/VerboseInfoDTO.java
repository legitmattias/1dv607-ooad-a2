package model.dto;

import java.util.List;

/**
 * Data Transfer Object (DTO) for verbose member information.
 * 
 * <p>
 * This DTO is used to transfer detailed information about a member, including
 * their owned items and any active contracts associated with those items.
 * </p>
 */
public class VerboseInfoDTO {
    private String id;
    private String name;
    private String email;
    private List<ItemDTO> ownedItems;

    /**
     * Default constructor for creating a blank VerboseInfoDTO.
     */
    public VerboseInfoDTO() {}

    /**
     * Constructor for creating a VerboseInfoDTO with all fields.
     * 
     * @param id         the member's unique ID.
     * @param name       the member's name.
     * @param email      the member's email.
     * @param ownedItems the list of items owned by the member.
     */
    public VerboseInfoDTO(String id, String name, String email, List<ItemDTO> ownedItems) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.ownedItems = ownedItems;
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

    public List<ItemDTO> getOwnedItems() {
        return ownedItems;
    }

    public void setOwnedItems(List<ItemDTO> ownedItems) {
        this.ownedItems = ownedItems;
    }

    /**
     * Returns a string representation of the object for debugging purposes.
     * This method should not be used for formatting or displaying data in the view.
     */
    @Override
    public String toString() {
        return "VerboseInfoDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", ownedItems=" + ownedItems +
                '}';
    }
}
