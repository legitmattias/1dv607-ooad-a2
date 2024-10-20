package controller;

import java.util.ArrayList;
import java.util.stream.Collectors;

import model.contract.ContractManager;
import model.contract.Contract;
import model.item.ItemManager;
import model.item.Item;
import model.member.MemberManager;
import model.member.Member;
import model.time.Time;
import model.database.MockDatabase;
import model.dto.*;
import model.exceptions.*;
import view.ModelView;

public class Controller {
  Time time;
  ContractManager contractManager;
  ItemManager itemManager;
  MemberManager memberManager;
  MockDatabase database;
  ModelView modelView;

  public Controller(MockDatabase database) {
    time = new Time();
    contractManager = new ContractManager(time.getDay(), database);
    itemManager = new ItemManager(time.getDay(), database);
    memberManager = new MemberManager(time.getDay(), database);
  }

  public void initialize() {
  }

  public void handleCreateMember() {
  }

  public void handleCreateItem() {
  }

  public void handleCreateContract() {
  }

  /**
   * Handles the request to retrieve full information about a member by their ID.
   * 
   * @param id the ID of the member to retrieve full information for.
   */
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

/**
 * Handles the request to retrieve and display simple information about all members.
 */
public void handleSimpleMemberInfo() {
  try {
      // Fetch the list of SimpleInfoDTOs by calling the private method.
      ArrayList<SimpleInfoDTO> simpleInfoDTOs = getSimpleMemberInfo();

      // Pass the DTOs to the view for presentation.
      modelView.presentSimpleMemberInfo(simpleInfoDTOs);

  } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
  }
}


  /**
   * Handles the request to retrieve verbose information about a member, including
   * owned items and active contracts.
   */
  public void handleVerboseMemberInfo() {
    try {
      VerboseInfoDTO verboseInfo = getVerboseMemberInfo(memberId);

      modelView.presentVerboseMemberInfo(verboseInfo);

    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage("Member not found: " + e.getMessage());

    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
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

/**
 * Retrieves the simple information of all members and returns an ArrayList of SimpleInfoDTOs.
 *
 * @return an ArrayList of SimpleInfoDTO objects containing the basic member information.
 */
private ArrayList<SimpleInfoDTO> getSimpleMemberInfo() {
  // Retrieve all members from the manager.
  ArrayList<Member> allMembers = memberManager.getMembers();

  // Convert members to SimpleInfoDTOs.
  return allMembers.stream()
      .map(member -> new SimpleInfoDTO(
          member.getId(),
          member.getName(),
          member.getEmail(),
          member.getCredits(),
          itemManager.getItemsOfMember(member).size() // Number of items owned by member.
      ))
      .collect(Collectors.toCollection(ArrayList::new));
}


  private VerboseInfoDTO getVerboseMemberInfo(String memberId) throws MemberNotFoundException {
    // Retrieve the member by ID.
    Member member = memberManager.getMemberById(memberId)
        .orElseThrow(() -> new MemberNotFoundException("Member with ID " + memberId + " was not found"));

    // Create the VerboseInfoDTO and populate with member details.
    VerboseInfoDTO verboseInfo = new VerboseInfoDTO(
        member.getId(),
        member.getName(),
        member.getEmail(),
        member.getPhonenumber(),
        member.getCredits(),
        member.getCreationDay());

    // Retrieve the list of items owned by the member.
    ArrayList<Item> ownedItems = itemManager.getItemsOfMember(member);

    // Create ItemDTOs and populate them in the VerboseInfoDTO.
    for (Item item : ownedItems) {
      // Create an ItemDTO.
      ItemDTO itemDTO = new ItemDTO(
          item.getId(),
          item.getName(),
          item.getCategory(),
          item.getDescription(),
          item.getCreationDay(),
          item.getCostPerDay());

      // Retrieve active contract for the item.
      contractManager.getActiveContractOfItem(item).ifPresent(contract -> {
        ContractDTO contractDTO = new ContractDTO(
            contract.getBorrower().getName(),
            contract.getStartDay(),
            contract.getEndDay());
        itemDTO.setActiveContract(contractDTO);
      });

      // Add the ItemDTO to the VerboseInfoDTO.
      verboseInfo.getItems().add(itemDTO);
    }

    return verboseInfo;
  }

  private void listMembers() {
  }

  private void listItems() {
  }
}
