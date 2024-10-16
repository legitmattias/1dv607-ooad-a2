package model.member;

import java.util.Objects;

/**
 * Represents a member in the system with associated attributes such as ID, name, email,
 * phone number, credits, and the day of creation.
 * 
 * <p>This class provides functionality to create a member, retrieve member attributes,
 * and compare member instances based on their unique identifiers.</p>
 *
 * <p>Each member is uniquely identified by their ID, and equality checks are performed
 * based on this ID. The class also implements hash code generation based on the ID,
 * making it suitable for use in collections such as hash tables.</p>
 */
public class Member {
  private String id;
  private String name;
  private String email;
  private String phonenumber;
  private int credits;
  private int creationDay;

  /**
   * Constructs a new {@link Member} with the specified details.
   *
   * @param id the unique identifier for the member.
   * @param name the name of the member.
   * @param email the email address of the member.
   * @param phonenumber the phone number of the member.
   * @param creationDay the day the member was created, represented as an integer.
   */
  public Member (String id, String name, String email, String phonenumber, int creationDay) {
    setId(id);
    setName(name);
    setEmail(email);
    setPhonenumber(phonenumber);
    setCreationDay(creationDay);
  }

  /**
   * Constructs a new {@link Member} as a copy of the specified {@link Member} instance.
   *
   * @param other the {@link Member} instance to copy from.
   */
  public Member (Member other) {
    setId(other.getId());
    setName(other.getName());
    setEmail(other.getEmail());
    setPhonenumber(other.getPhonenumber());
    setCreationDay(other.getCreationDay());
  }

  /**
   * {@inheritDoc}
   * 
   * <p>This method compares this {@link Member} object to the specified object for equality.
   * It checks whether the specified object is an instance of the {@link Member} class
   * and compares their unique identifiers to determine if they are equal.</p>
   */
  @Override
  public boolean equals (Object object) {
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
   * <p>This method returns a hash code value for this {@link Member} object.
   * The hash code is computed based on the unique identifier of the {@link Member}. </p>
   */
  @Override
  public int hashCode () {
    return Objects.hash(getId());
  }

  public String getId () {
    return id;
  }

  private void setId (String id) {
    this.id = id;
  }

  public String getName () {
    return name;
  }

  public void setName (String name) {
    this.name = name;
  }

  public String getEmail () {
    return email;
  }

  public void setEmail (String email) {
    this.email = email;
  }

  public String getPhonenumber () {
    return phonenumber;
  }

  public void setPhonenumber (String phonenumber) {
    this.phonenumber = phonenumber;
  }

  public int getCredits () {
    return credits;
  }

  public void setCredits (int credits) {
    this.credits = credits;
  }

  public int getCreationDay () {
    return creationDay;
  }

  private void setCreationDay (int creationDay) {
    this.creationDay = creationDay;
  }
}
