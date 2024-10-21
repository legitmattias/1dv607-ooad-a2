package model.member;

import java.util.Map;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;
import model.utils.IdGenerator;
import model.database.MemberDataSource;
import model.exceptions.MemberNotFoundException;
import model.time.TimeObserver;

/**
 * Manages a collection of {@link Member} objects, providing methods to add,
 * update,
 * retrieve, and delete members. This class acts as a controller for
 * member-related
 * operations, ensuring member uniqueness based on email and phone number.
 */
public class MemberManager implements TimeObserver {
  private ArrayList<Member> members;
  private MemberFactory memberFactory;
  private int currentDay;

  /**
   * Constructs a {@link MemberManager} instance with the specified current day
   * and
   * loads the members from the provided data source.
   *
   * @param currentDay the current day to be set for member creation.
   * @param database   the {@link MemberDataSource} used to load existing members.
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
   * Retrieves a list of deep copies of all members.
   * 
   * @return a {@link ArrayList} of copied {@link Member} objects.
   */
  public ArrayList<Member> getMembers() {
    return members.stream()
        .map(Member::new)
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Finds and retrieves a member by their unique identifier.
   * 
   * @param id the unique identifier of the member.
   * @return an {@link Optional} containing the found member if it exists, or
   *         empty if not found.
   */
  public Optional<Member> getMemberById(String id) {
    return members.stream()
        .filter(member -> id.equals(member.getId()))
        .findFirst()
        .map(Member::new);
  }

  /**
   * Adds a new member to the member list, ensuring that the email and phone
   * number are unique.
   * 
   * @param name        the name of the new member.
   * @param email       the email address of the new member.
   * @param phonenumber the phone number of the new member.
   * @throws IllegalArgumentException if the email or phone number are already
   *                                  taken.
   */
  public void add(String name, String email, String phonenumber) {
    validateMemberUniqueness(email, phonenumber);

    Member newMember = memberFactory.createMember(name, email, phonenumber, getCurrentDay());

    members.add(newMember);
  }

  /**
   * Updates an existing member's details, ensuring the email and phone number are
   * still unique.
   * 
   * @param newMemberData the {@link Member} object containing the updated member
   *                      details.
   * @throws MemberNotFoundException if the member is not found or the new
   *                                 email/phone are already taken.
   */
  public void update(Member newMemberData) {
    validateMemberUniqueness(newMemberData);

    findMember(newMemberData).ifPresentOrElse(
        memberToUpdate -> updateMemberFields(memberToUpdate, newMemberData),
        () -> {
          throw new MemberNotFoundException("Member was not found");
        });
  }

  /**
   * Updates the credits of members in the current list based on the provided
   * list.
   * 
   * @param membersToUpdate a list of members with updated credit values.
   * @throws NullPointerException if {@code membersToUpdate} is null.
   */
  public void updateCredits(ArrayList<Member> membersToUpdate) {
    Map<Member, Integer> updateMap = membersToUpdate.stream()
        .collect(Collectors.toMap(member -> member, Member::getCredits));

    members.stream()
        .filter(updateMap::containsKey)
        .forEach(member -> member.setCredits(updateMap.get(member)));
  }

  /**
   * Removes a member from the member list.
   * 
   * @param member the {@link Member} to remove.
   */
  public void delete(Member member) {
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

  private void validateMemberUniqueness(Member newMemberData) {
    ArrayList<String> errors = new ArrayList<String>();

    if (isEmailTaken(newMemberData)) {
      errors.add("Email is taken");
    }

    if (isPhoneNumberTaken(newMemberData)) {
      errors.add("Phone number is taken");
    }

    if (!errors.isEmpty()) {
      throw new IllegalArgumentException(String.join(", ", errors));
    }
  }

  private void validateMemberUniqueness(String email, String phonenumber) {
    ArrayList<String> errors = new ArrayList<String>();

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

  private boolean isEmailTaken(Member newMemberData) {
    return members
        .stream()
        .filter(member -> !member.equals(newMemberData))
        .anyMatch(member -> member.getEmail().equals(newMemberData.getEmail()));
  }

  private boolean isPhoneNumberTaken(Member newMemberData) {
    return members
        .stream()
        .filter(member -> !member.equals(newMemberData))
        .anyMatch(member -> member.getPhoneNumber().equals(newMemberData.getPhoneNumber()));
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
