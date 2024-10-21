package model.dto;

/**
 * Data Transfer Object (DTO) for simple member information.
 * 
 * <p>
 * This DTO is used to transfer basic information about a member, such as their
 * name, email, and number of owned items.
 * </p>
 */
public class SimpleInfoDto {
  private String id;
  private String name;
  private String email;
  private int credits;
  private int numberOfItems;

  /**
   * Default constructor for creating a blank SimpleInfoDto.
   */
  public SimpleInfoDto() {
  }

  /**
   * Constructor for creating a SimpleInfoDto with all fields.
   * 
   * @param id            the member's unique ID.
   * @param name          the member's name.
   * @param email         the member's email.
   * @param credits       the member's credits.
   * @param numberOfItems the number of items the member owns.
   */
  public SimpleInfoDto(String id, String name, String email, int credits, int numberOfItems) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.credits = credits;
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

  public int getCredits() {
    return this.credits;
  }

  public void setCredits(int credits) {
    this.credits = credits;
  }

  public int getNumberOfItems() {
    return numberOfItems;
  }

  public void setNumberOfItems(int numberOfItems) {
    this.numberOfItems = numberOfItems;
  }

  /**
   * {@inheritDoc}
   * <p>
   * This method returns a string representation of the simple member info for
   * debugging purposes.
   * </p>
   */
  @Override
  public String toString() {
    return "SimpleInfoDto{" +
        "id='" + id + '\'' +
        ", name='" + name + '\'' +
        ", email='" + email + '\'' +
        ", numberOfItems=" + numberOfItems +
        '}';
  }
}
