package model.member;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

import model.utils.IdGenerator;

public class MemberManager {
  private ArrayList<Member> members = new ArrayList<Member>();
  private MemberFactory memberFactory = new MemberFactory(new IdGenerator());
  private int currentDay;

  public MemberManager (int currentDay) {
    this.setCurrentDay(currentDay);
  }

  private void setCurrentDay (int currentDay) {
    this.currentDay = currentDay;
  }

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
    if (isEmailTaken(member.getEmail())) {
      throw new IllegalArgumentException("Email is taken");
    }
    
    if (isPhonenumberTaken(member.getPhonenumber())) {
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
    if (isEmailTaken(email)) {
        throw new IllegalArgumentException("Email is taken");
      }
      
    if (isPhonenumberTaken(phonenumber)) {
      throw new IllegalArgumentException("phone number is taken");
    }

    memberFactory.createMember(name, email, phonenumber, this.currentDay);
  }

  public void deleteMember (Member member) {
    members.remove(member);
  }

  private boolean isEmailTaken (String email) {
    return members.stream()
      .anyMatch(member -> email.equals(member.getEmail()));
  }

  private boolean isPhonenumberTaken (String phonenumber) {
    return members.stream()
      .anyMatch(member -> phonenumber.equals(member.getPhonenumber()));
  }
}
