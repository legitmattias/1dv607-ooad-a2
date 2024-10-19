package model.dto;

/**
 * Data Transfer Object (DTO) for Member.
 * 
 * <p>
 * This class is used to transfer relevant data from the Member object to the view layer.
 * It contains only the necessary fields for display purposes and no business logic.
 * </p>
 */
public class MemberDTO {
    private String id;
    private String name;
    private String email;
    private String phoneNumber;
    private int credits;
    private int creationDay;

    /**
     * Default constructor for creating a blank MemberDTO.
     */
    public MemberDTO() {}

    /**
     * Constructor for creating a MemberDTO with all fields.
     * 
     * @param id          the member's unique ID.
     * @param name        the member's name.
     * @param email       the member's email.
     * @param phoneNumber the member's phone number.
     * @param credits     the member's credits.
     * @param creationDay the day the member was created.
     */
    public MemberDTO(String id, String name, String email, String phoneNumber, int credits, int creationDay) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.credits = credits;
        this.creationDay = creationDay;
    }

    // Getters and setters for all fields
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getCreationDay() {
        return creationDay;
    }

    public void setCreationDay(int creationDay) {
        this.creationDay = creationDay;
    }

    /**
     * Converts the MemberDTO to a string representation for easy viewing.
     * 
     * This method is used for debugging purposes and should not be used for 
     * formatting or displaying data in the view.
     * 
     * @return a string representation of the MemberDTO.
     */
    @Override
    public String toString() {
        return "MemberDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", credits=" + credits +
                ", creationDay=" + creationDay +
                '}';
    }
}
