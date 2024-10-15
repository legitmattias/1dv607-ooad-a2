package model.member;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class MemberManager {
  private ArrayList<Member> members = new ArrayList<Member>();
  private MemberFactory memberFactory = new MemberFactory();
  private int currentDay;

  public ArrayList<Member> getMembers () {
    return members.stream()
      .map(Member::new)
      .collect(Collectors.toCollection(ArrayList::new));
  }

  public Optional<Member> getMemberById (String id) {
    return members.stream()
      .filter(member -> member.getId().equals(id))
      .findFirst()
      .map(member -> new Member(member));
  }

  private Optional<Member> findMember (Member member) {
    return members.stream()
      .filter(currentMember -> currentMember.equals(member))
      .findFirst();
  }

  public void updateMember (Member member) {
    if (isEmailAvailable(member.getEmail())) {
      throw new IllegalArgumentException("Email is taken");
    }
    
    if (isPhonenumberAvailable(member.getPhonenumber())) {
      throw new IllegalArgumentException("phone number is taken");
    }

    findMember(member).ifPresent(memberToUpdate -> {
      memberToUpdate.setName(member.getName());
      memberToUpdate.setEmail(member.getEmail());
      memberToUpdate.setPhonenumber(member.getPhonenumber());
      memberToUpdate.setCredits(member.getCredits());
    });
  }

  public void addMember (String name, String email, String phonenumber) {
    if (isEmailAvailable(email)) {
        throw new IllegalArgumentException("Email is taken");
      }
      
    if (isPhonenumberAvailable(phonenumber)) {
      throw new IllegalArgumentException("phone number is taken");
    }

    memberFactory.createMember(name, email, phonenumber, this.currentDay);
  }

  public void deleteMember (Member member) {
    members.remove(member);
  }

  private boolean isEmailAvailable (String email) {
    return members.stream()
      .anyMatch(member -> email.equals(member.getEmail()));
  }

  private boolean isPhonenumberAvailable (String phonenumber) {
    return members.stream()
      .anyMatch(member -> phonenumber.equals(member.getPhonenumber()));
  }
}
