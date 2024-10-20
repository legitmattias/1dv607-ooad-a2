package controller;

import java.util.ArrayList;
import java.util.stream.Collectors;

import model.contract.ContractManager;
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
          member.getPhoneNumber(), member.getCredits(), member.getCreationDay());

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
   * Handles the request to retrieve and display simple information about all
   * members.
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
   * Handles the request to retrieve and display verbose information about all
   * members,
   * including owned items and active contracts.
   */
  public void handleVerboseMemberInfo() {
    try {
      // Fetch the list of VerboseInfoDTOs by calling the private method.
      ArrayList<VerboseInfoDTO> verboseInfoDTOs = getVerboseMemberInfo();

      // Pass the DTOs to the view for presentation.
      modelView.presentVerboseMemberInfo(verboseInfoDTOs);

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
   * Retrieves the simple information of all members and returns an ArrayList of
   * SimpleInfoDTOs.
   *
   * @return an ArrayList of SimpleInfoDTO objects containing the basic member
   *         information.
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

  /**
   * Retrieves the verbose information of all members, including owned items and
   * active contracts.
   * Returns an ArrayList of VerboseInfoDTO objects.
   *
   * @return an ArrayList of VerboseInfoDTO objects containing detailed member
   *         information.
   */
  private ArrayList<VerboseInfoDTO> getVerboseMemberInfo() {
    // Retrieve all members from the manager.
    ArrayList<Member> allMembers = memberManager.getMembers();

    // Convert members to VerboseInfoDTOs.
    return allMembers.stream()
        .map(member -> {
          // Create the VerboseInfoDTO for the member.
          VerboseInfoDTO verboseInfoDTO = new VerboseInfoDTO(
              member.getId(),
              member.getName(),
              member.getEmail(),
              member.getPhoneNumber(),
              member.getCredits(),
              member.getCreationDay());

          // Retrieve the member's owned items.
          ArrayList<Item> ownedItems = itemManager.getItemsOfMember(member);

          // For each owned item, create an ItemDTO and check for an active contract.
          for (Item item : ownedItems) {
            ItemDTO itemDTO = new ItemDTO(
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getDescription(),
                item.getCreationDay(),
                item.getCostPerDay());

            // Retrieve the active contract, if any, and set it on the ItemDTO.
            contractManager.getActiveContractOfItem(item).ifPresent(contract -> {
              ContractDTO contractDTO = new ContractDTO(
                  contract.getBorrower().getName(),
                  contract.getStartDay(),
                  contract.getEndDay());
              itemDTO.setActiveContract(contractDTO);
            });

            // Add the item to the VerboseInfoDTO.
            verboseInfoDTO.getItems().add(itemDTO);
          }

          return verboseInfoDTO;
        })
        .collect(Collectors.toCollection(ArrayList::new));
  }

  private void listMembers() {
  }

  private void listItems() {
  }
}
