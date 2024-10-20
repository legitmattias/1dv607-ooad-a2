package model.member;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;
import model.utils.IdGenerator;
import model.database.MemberDataSource;

/**
 * Manages a collection of {@link Member} objects, providing methods to add, update,
 * retrieve, and delete members. This class acts as a controller for member-related
 * operations, ensuring member uniqueness based on email and phone number.
 *
 * <p>
 * The {@link MemberManager} maintains a list of members and provides functionality
 * to create new members, retrieve existing members by their unique identifiers, 
 * and update or remove members as necessary. It also includes validation methods 
 * to ensure that no duplicate members are added.
 * </p>
 *
 * <p>
 * The current day is maintained to track when members were created and is used when 
 * creating new members.
 * </p>
 */
public class MemberManager implements TimeObserver {
  private ArrayList<Member> members;
  private MemberFactory memberFactory;
  private int currentDay;

  /**
   * Constructs a {@link MemberManager} instance with the specified current day.
   *
   * @param currentDay the current day to be set for member creation.
   */
  public MemberManager(int currentDay, MemberDataSource database) {
    memberFactory = new MemberFactory(new IdGenerator());
    setCurrentDay(currentDay);

    loadData(database);
  }

  public void onDayAdvance(int day) {
    setCurrentDay(day);
  }

  private int getCurrentDay() {
    return currentDay;
  }

  private void setCurrentDay(int currentDay) {
    if (currentDay < 0) {
      throw new IllegalArgumentException("Current day cannot be negative");
    }

    this.currentDay = currentDay;
  }

  /**
   * Retrieves a copy of the list of members.
   * 
   * @return an {@link ArrayList} containing deep copies of the current members.
   */
  public ArrayList<Member> getMembers() {
    return members.stream()
      .map(Member::new)
      .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Retrieves a member by their unique identifier.
   *
   * @param id the unique identifier.
   * @return an {@link Optional} containing a deep copy of the member if found,
   *         or an empty {@link Optional} if no member with the given ID exists.
   */
  public Optional<Member> getMemberById(String id) {
    return members.stream()
      .filter(member -> id.equals(member.getId()))
      .findFirst()
      .map(Member::new);
  }

  /**
   * Adds a new member to the list of members.
   *
   * @param name the name of the new member.
   * @param email the email address of the new member.
   * @param phonenumber the phone number of the new member.
   */
  public void addMember(String name, String email, String phonenumber) {
    validateMemberUniqueness(email, phonenumber);

    Member newMember = memberFactory.createMember(name, email, phonenumber, getCurrentDay());

    members.add(newMember);
  }

  /**
   * Updates the details of an existing member.
   *
   * @param newMemberData the {@link Member} object containing updated member details.
   */
  public void updateMember(Member newMemberData) {
    validateMemberUniqueness(newMemberData.getEmail(), newMemberData.getPhoneNumber());

    findMember(newMemberData).ifPresentOrElse(
      memberToUpdate -> updateMemberFields(memberToUpdate, newMemberData),
      () -> { throw new IllegalArgumentException("Member was not found"); });
  }

  /**
   * Removes a member from the list of members.
   *
   * @param member the {@link Member} object to be removed.
   */
  public void deleteMember(Member member) {
    members.remove(member);
  }

  private Optional<Member> findMember(Member member) {
    return members.stream()
      .filter(currentMember -> currentMember.equals(member))
      .findFirst();
  }

  private void updateMemberFields(Member memberToUpdate, Member newMemberData) {
    memberToUpdate.setName(newMemberData.getName());
    memberToUpdate.setEmail(newMemberData.getEmail());
    memberToUpdate.setPhoneNumber(newMemberData.getPhoneNumber());
    memberToUpdate.setCredits(newMemberData.getCredits());
  }

  private void validateMemberUniqueness(String email, String phonenumber) {
    ArrayList<String> errors = new ArrayList<>();

    if (isEmailTaken(email)) {
      errors.add("Email is taken");
    }

    if (isPhonenumberTaken(phonenumber)) {
      errors.add("Phone number is taken");
    }

    if (!errors.isEmpty()) {
      throw new IllegalArgumentException(String.join(", ", errors));
    }
  }

  private boolean isEmailTaken(String email) {
    return members.stream()
      .anyMatch(member -> email.equals(member.getEmail()));
  }

  private boolean isPhonenumberTaken(String phonenumber) {
    return members.stream()
      .anyMatch(member -> phonenumber.equals(member.getPhoneNumber()));
  }

  private void loadData(MemberDataSource database) {
    members = database.loadMembers();
  }
}
