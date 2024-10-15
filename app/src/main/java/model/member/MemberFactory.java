package model.member;

import model.utils.IdGenerator;

public class MemberFactory {
  private IdGenerator idGenerator;

  public MemberFactory (IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  public Member createMember (String name, String email, String phonenumber, int creationDay) {
    String id = this.idGenerator.generateId();

    return new Member(id, name, email, phonenumber, creationDay);
  }
}
