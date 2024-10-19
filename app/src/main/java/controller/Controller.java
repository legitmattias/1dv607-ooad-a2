package controller;

import model.contract.ContractManager;
import model.contract.Contract;
import model.item.ItemManager;
import model.item.Item;
import model.member.MemberManager;
import model.member.Member;
import model.time.Time;
import model.dto.*;
import model.exceptions.*;

public class Controller {
  Time time;
  ContractManager contractManager;
  ItemManager itemManager;
  MemberManager memberManager;
  MockDatabase database;
  ModelView modelView;

  public Controller() {
    time = new Time();
    database = new MockDatabase();
    contractManager = new ContractManager(database, time.getDay());
    itemManager = new ItemManager(database, time.getDay());
    memberManager = new MemberManager(database, time.getDay());
  }

  public void initialize() {
  }

  public void handleCreateMember() {
  }

  public void handleCreateItem() {
  }

  public void handleCreateContract() {
  }

  public void handleFullMemberInfo(String id) {
    try {
      // Call private method to get the full Member info.
      Member member = getFullMemberInfo(id);

      // Create a MemberDTO object to pass to the view.
      MemberDTO memberDTO = new MemberDTO(member.getId(), member.getName(), member.getEmail(),
          member.getPhonenumber(), member.getCredits(), member.getCreationDay());

      // Pass the MemberDTO object to the modelView for presentation.
      modelView.presentFullMemberInfo(memberDTO);

    } catch (MemberNotFoundException e) {
      // Handle exception if member is not found.
      modelView.displayErrorMessage("Member not found: " + e.getMessage());
    } catch (Exception e) {
      // Handle any unexpected exceptions.
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  public void handleSimpleMemberInfo(String id) {
    try {
      SimpleMemberDTO simpleMemberDTO = getSimpleMemberInfo(id);

      modelView.presentSimpleMemberInfo(simpleMemberDTO);

    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage("Member not found: " + e.getMessage());
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  public void handleVerboseMemberInfo() {
  }

  public void handleAdvanceDay() {
  }

  public void handleDeleteMember() {
  }

  private void createItem() {
  }

  private void createContract() {
  }

  private void createMember() {
  }

  private Member getFullMemberInfo(String id) {
    // Get a copy of the member object.
    return memberManager.getMemberById(id)
        .orElseThrow(() -> new MemberNotFoundException("Member with ID " + id + " not found"));
  }

  private SimpleInfoDTO getSimpleMemberInfo(String id) {
    // Get a copy of the member object.
    Member member = memberManager.getMemberById(id)
        .orElseThrow(() -> new MemberNotFoundException("Member with ID " + id + " not found"));

    int numberOfItems = itemManager.getItemsOfMember(member).size();

    // Create a SimpleMemberDTO using the member's data
    return new SimpleInfoDTO(
        member.getId(),
        member.getName(),
        member.getEmail(),
        numberOfItems);
  }

  private void getVerboseMemberInfo() {
  }

  private void listMembers() {
  }

  private void listItems() {
  }
}
