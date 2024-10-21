package model.member;

import java.util.Objects;

/**
 * Represents a member in the system with associated attributes such as ID,
 * name, email,
 * phone number, credits, and the day of creation.
 * 
 * <p>
 * This class provides functionality to create a member, retrieve member
 * attributes,
 * and compare member instances based on their unique identifiers.
 * </p>
 *
 * <p>
 * Each member is uniquely identified by their ID, and equality checks are
 * performed
 * based on this ID. The class also implements hash code generation based on the
 * ID,
 * making it suitable for use in collections such as hash tables.
 * </p>
 */
public class Member {
  private String id;
  private String name;
  private String email;
  private String phoneNumber;
  private int credits;
  private int creationDay;

  /**
   * Constructs a new {@link Member} with the specified details.
   *
   * @param id the unique identifier for the member.
   * @param name the name of the member.
   * @param email the email address of the member.
   * @param phoneNumber the phone number of the member.
   * @param creationDay the day the member was created, represented as an integer.
   */
  public Member(String id, String name, String email, String phoneNumber, int creationDay) {
    setId(id);
    setName(name);
    setEmail(email);
    setPhoneNumber(phoneNumber);
    setCreationDay(creationDay);
    setCredits(0);
  }

  /**
   * Constructs a new {@link Member} as a copy of the specified {@link Member}
   * instance.
   *
   * @param other the {@link Member} instance to copy from.
   */
  public Member(Member other) {
    setId(other.getId());
    setName(other.getName());
    setEmail(other.getEmail());
    setPhoneNumber(other.getPhoneNumber());
    setCreationDay(other.getCreationDay());
    setCredits(other.getCredits());
  }

  /**
   * {@inheritDoc}
   * 
   * <p>
   * This method compares this {@link Member} object to the specified object for
   * equality.
   * It checks whether the specified object is an instance of the {@link Member}
   * class
   * and compares their unique identifiers to determine if they are equal.
   * </p>
   */
  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }

    if (object == null || getClass() != object.getClass()) {
      return false;
    }

    Member member = (Member) object;
    return getId().equals(member.getId());
  }

  /**
   * {@inheritdoc}
   *
   * <p>
   * This method returns a hash code value for this {@link Member} object.
   * The hash code is computed based on the unique identifier of the
   * {@link Member}.
   * </p>
   */
  @Override
  public int hashCode() {
    return Objects.hash(getId());
  }

  public String getId() {
    return id;
  }

  private void setId(String id) {
    // Regex to ensure the ID is exactly 6 alphanumeric characters
    if (id != null && id.matches("^[A-Z0-9]{6}$")) {
      this.id = id;
    } else {
      throw new IllegalArgumentException("ID must be exactly 6 alphanumeric characters.");
    }
  }

  public String getName() {
    return name;
  }

  /**
   * Set name of member.
   *
   * @param name the name to be set.
   */
  public void setName(String name) {
    if (name == null) {
      throw new IllegalArgumentException("Name cannot be null.");
    }

    String trimmedName = name.trim();

    if (trimmedName.isBlank() || trimmedName.length() < 2) {
      throw new IllegalArgumentException("Name must be at least 2 characters long and not just whitespace.");
    }

    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  /**
   * Validate and set email.
   *
   * @param email email to be set.
   */
  public void setEmail(String email) {
    if (email == null) {
      throw new IllegalArgumentException("Email cannot be null");
    }

    // Regex for validating email format.
    String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    if (!email.matches(emailRegex)) {
      throw new IllegalArgumentException("Invalid email format.");
    }

    this.email = email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  /**
   * Validate and set phone number.
   *
   * @param phoneNumber phone number to be set.
   */
  public void setPhoneNumber(String phoneNumber) {
    if (phoneNumber == null) {
      throw new IllegalArgumentException("Phone number cannot be null");
    }

    // Remove spaces and dashes for validation and storage
    String cleanedPhoneNumber = phoneNumber.replaceAll("[\\s-]", "");

    // Regular expression to match a Swedish phone number format
    String phoneRegex = "^(0\\d{6,10}|\\+46\\d{6,10})$";

    if (!cleanedPhoneNumber.matches(phoneRegex)) {
      throw new IllegalArgumentException("Invalid phone number format. Must be a valid Swedish phone number.");
    }

    this.phoneNumber = cleanedPhoneNumber; // Store the cleaned number (without spaces or dashes)
  }

  public int getCredits() {
    return credits;
  }

  /**
   * Set credits, if supplied credits is greater than or equal to 0.
   *
   * @param credits credits to be set.
   */
  public void setCredits(int credits) {
    if (credits < 0) {
      throw new IllegalArgumentException("Credits must be a positive integer greater than zero.");
    }

    this.credits = credits;
  }

  public int getCreationDay() {
    return creationDay;
  }

  /**
   * Set creation day for member, if supplied creationDay is greater or equal to 0.
   *
   * @param creationDay creation day for member.
   */
  private void setCreationDay(int creationDay) {
    if (creationDay < 0) {
      throw new IllegalArgumentException("Creation day must be a positive integer greater than zero.");
    }

    this.creationDay = creationDay;
  }
}
