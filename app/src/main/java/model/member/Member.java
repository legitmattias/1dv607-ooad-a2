package model.member;

import java.util.Objects;

public class Member {
  private String id;
  private String name;
  private String email;
  private String phonenumber;
  private int credits;
  private int creationDay;

  public Member (String id, String name, String email, String phonenumber, int creationDay) {
    this.setId(id);
    this.setName(name);
    this.setEmail(email);
    this.setPhonenumber(phonenumber);
    this.setCreationDay(creationDay);
  }

  public Member (Member other) {
    this.setId(other.getId());
    this.setName(other.getName());
    this.setEmail(other.getEmail());
    this.setPhonenumber(other.getPhonenumber());
    this.setCreationDay(other.getCreationDay());
  }

  public boolean equals (Object object) {
    if (this == object) {
      return true;
    }

    if (object == null || getClass() != object.getClass()) {
      return false;
    }

    Member member = (Member) object;
    return this.id.equals(member.getId());
  }

  public int hashCode () {
    return Objects.hash(this.getId());
  }

  public String getId () {
    return this.id;
  }

  private void setId (String id) {}

  public String getName () {
    return this.name;
  }

  public void setName (String name) {}

  public String getEmail () {
    return this.email;
  }

  public void setEmail (String email) {}

  public String getPhonenumber () {
    return this.phonenumber;
  }

  public void setPhonenumber (String phonenumber) {}

  public int getCredits () {
    return this.credits;
  }

  public void setCredits (int credits) {}

  public int getCreationDay () {
    return this.creationDay;
  }

  private void setCreationDay (int creationDay) {}
}
