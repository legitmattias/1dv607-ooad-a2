package model.member;

import model.utils.IdGenerator;

/**
 * The {@link MemberFactory} class is responsible for creating {@link Member}
 * instances.
 * It utilizes an {@link IdGenerator} to ensure that each member has a unique
 * identifier.
 *
 * <p>
 * This factory pattern allows for the encapsulation of the member creation
 * logic,
 * enabling consistent member instantiation throughout the application.
 * It abstracts away the details of how a member is created, promoting loose
 * coupling.
 * </p>
 */
public class MemberFactory {
  private IdGenerator idGenerator;

  /**
   * Constructs a {@link MemberFactory} instance with the specified
   * {@link IdGenerator}.
   *
   * @param idGenerator an instance of {@link IdGenerator} used to generate unique
   *                    IDs for members.
   */
  public MemberFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  /**
   * Creates a new {@link Member} instance with a unique identifier.
   *
   * @param name        the name of the new member.
   * @param email       the email of the new member.
   * @param phonenumber the phone number of the new member.
   * @param creationDay the day of creation represented as an integer.
   * @return a new {@link Member} with the specified details.
   */
  public Member createMember(String name, String email, String phonenumber, int creationDay) {
    String id = idGenerator.generateId();

    return new Member(id, name, email, phonenumber, creationDay);
  }
}
