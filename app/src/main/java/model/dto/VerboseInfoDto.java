package model.dto;

import java.util.ArrayList;

/**
 * Data Transfer Object (DTO) for verbose member information.
 */
public class VerboseInfoDto {
  private String id;
  private String name;
  private String email;
  private String phonenumber;
  private int credits;
  private int creationDay;
  private ArrayList<ItemDto> items;

  /**
   * Constructor to create a new {@link VerboseInfoDto} instance.
   *
   * @param id          the unique identifier for the member.
   * @param name        the name of the member.
   * @param email       the email of the member.
   * @param phonenumber the phone number of the member.
   * @param credits     the current credits of the member.
   * @param creationDay the day the member was created.
   */
  public VerboseInfoDto(String id, String name, String email, String phonenumber, int credits, int creationDay) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.phonenumber = phonenumber;
    this.credits = credits;
    this.creationDay = creationDay;
    this.items = new ArrayList<>();
  }

  // Getters
  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  public String getPhonenumber() {
    return phonenumber;
  }

  public int getCredits() {
    return credits;
  }

  public int getCreationDay() {
    return creationDay;
  }

  public ArrayList<ItemDto> getItems() {
    return new ArrayList<>(items);
  }

  // Add an item to the member's list.
  public void addItem(ItemDto itemDto) {
    items.add(itemDto);
  }

  /**
   * {@inheritDoc}
   * <p>
   * This method returns a string representation of the verbose member info for
   * debugging purposes.
   * </p>
   */
  @Override
  public String toString() {
    return "VerboseInfoDto{"
        + "id='" + id + '\''
        + ", name='" + name + '\''
        + ", email='" + email + '\''
        + ", phonenumber='" + phonenumber + '\''
        + ", credits=" + credits
        + ", creationDay=" + creationDay
        + ", items=" + items
        + '}';
  }
}
