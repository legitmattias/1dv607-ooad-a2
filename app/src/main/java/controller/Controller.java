package controller;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.InputMismatchException;
import java.util.Scanner;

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
   * Handles the request to retrieve and display full information about a member.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleFullMemberInfo(Scanner scanner) {
    try {
      // Retrieve all members from the manager.
      ArrayList<Member> allMembers = getAllMembers();

      // Convert members to MemberDTOs.
      ArrayList<MemberDTO> memberDTOs = convertMembersToDTOs(allMembers);

      // Prompt the user for a member selection.
      int memberIndex = promptUserForMemberSelection(memberDTOs, scanner);

      if (memberIndex == -1) {
        // User canceled the operation.
        return;
      }

      // Get the selected MemberDTO based on the user's choice.
      MemberDTO selectedMemberDTO = memberDTOs.get(memberIndex);

      // Pass the selected MemberDTO to the view for full presentation.
      modelView.presentFullMemberInfo(selectedMemberDTO);

    } catch (Exception e) {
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

  /**
   * Handles the request to delete a member by their ID.
   * 
   * <p>
   * This method attempts to delete a member from the system by first retrieving
   * the member with the provided ID, and then calling
   * {@link MemberManager#delete(Member)}
   * to remove the member. If the member is not found, a
   * {@link MemberNotFoundException}
   * is thrown and handled.
   * </p>
   *
   * @param memberId the ID of the member to be deleted.
   */
  public void handleDeleteMember(String memberId, Scanner scanner) {
    try {
      // Attempt to delete the member with the given ID.
      deleteCurrentUser(memberId, scanner);

      // Inform the view that the member was deleted successfully.
      modelView.displayMessage("Member with ID " + memberId + " was successfully deleted.");
    } catch (MemberNotFoundException e) {
      // Handle the case where the member with the provided ID is not found.
      modelView.displayErrorMessage("Member not found: " + e.getMessage());
    } catch (Exception e) {
      // Handle any unexpected exceptions.
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles the request to delete a member by their ID.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleDeleteMember(Scanner scanner) {
    try {
      // Retrieve all members from the manager.
      ArrayList<Member> allMembers = getAllMembers();

      // Convert members to MemberDTOs.
      ArrayList<MemberDTO> memberDTOs = convertMembersToDTOs(allMembers);

      // Prompt the user for a member selection.
      int memberIndex = promptUserForMemberSelection(memberDTOs, scanner);

      if (memberIndex == -1) {
        // User canceled the operation.
        return;
      }

      // Delete the selected member.
      Member selectedMember = allMembers.get(memberIndex);

      // Ask for confirmation before deleting the member.
      processMemberDeletion(selectedMember, scanner);

    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage("Member not found: " + e.getMessage());
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  private void createItem() {
  }

  private void createContract() {
  }

  private void createMember() {
  }

  /**
   * Retrieves the simple information of all members and returns an ArrayList of
   * SimpleInfoDTOs.
   *
   * @return an ArrayList of SimpleInfoDTO objects containing the basic member
   *         information.
   */
  private ArrayList<SimpleInfoDTO> getSimpleMemberInfo() {

    // Retrieve all members and convert to SimpleInfoDTOs.
    return getAllMembers().stream()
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

    // Retrieve all members and convert to VerboseInfoDTOs.
    return getAllMembers().stream()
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

  /**
   * Retrieves all members from the {@link MemberManager}.
   *
   * <p>
   * This method fetches a list of all members from the memberManager
   * and returns them as an {@link ArrayList} of {@link Member} objects.
   * </p>
   *
   * @return an {@link ArrayList} of {@link Member} objects representing all
   *         members.
   */
  private ArrayList<Member> getAllMembers() {
    return memberManager.getMembers();
  }

  /**
   * Retrieves all items from the {@link ItemManager}.
   *
   * <p>
   * This method fetches a list of all items from the itemManager
   * and returns them as an {@link ArrayList} of {@link Item} objects.
   * </p>
   *
   * @return an {@link ArrayList} of {@link Item} objects representing all items.
   */
  private ArrayList<Item> getAllItems() {
    return itemManager.getItems();
  }

  /**
   * Deletes the member with the specified ID.
   *
   * <p>
   * This method retrieves the member by their ID, and then calls
   * {@link MemberManager#delete(Member)} to remove the member from the system.
   * </p>
   *
   * @param memberId the ID of the member to be deleted.
   * @throws MemberNotFoundException if the member with the specified ID is not
   *                                 found.
   */
  private void deleteCurrentUser(String memberId, Scanner scanner) {
    Member memberToDelete = memberManager.getMemberById(memberId)
        .orElseThrow(() -> new MemberNotFoundException("Member with ID " + memberId + " not found"));

    // Ask for confirmation before deleting the member.
    processMemberDeletion(memberToDelete, scanner);
  }

  /**
   * Deletes the given member using the {@link MemberManager}.
   *
   * @param member the {@link Member} object to be deleted.
   * @throws MemberNotFoundException if the member is not found in the system.
   */
  private void deleteMember(Member member) throws MemberNotFoundException {
    // Call the MemberManager to delete the member.
    memberManager.delete(member);
  }

  /**
   * Converts a list of {@link Member} objects to a list of {@link MemberDTO}
   * objects.
   *
   * @param allMembers the list of {@link Member} objects to be converted.
   * @return an {@link ArrayList} of {@link MemberDTO} objects.
   */
  private ArrayList<MemberDTO> convertMembersToDTOs(ArrayList<Member> allMembers) {
    return allMembers.stream()
        .map(member -> new MemberDTO(
            member.getId(),
            member.getName(),
            member.getEmail(),
            member.getPhoneNumber(),
            member.getCredits(),
            member.getCreationDay()))
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Prompts the user to select a member from the provided list of
   * {@link MemberDTO}s.
   *
   * @param memberDTOs the list of {@link MemberDTO} objects to display for
   *                   selection.
   * @param scanner    the {@link Scanner} to capture user input.
   * @return the index of the selected member in the list, or -1 if the selection
   *         is invalid.
   */
  private int promptUserForMemberSelection(ArrayList<MemberDTO> memberDTOs, Scanner scanner) {
    int userChoice = -1;

    // Loop until a valid choice is made.
    while (userChoice < 0 || userChoice > memberDTOs.size()) {
      try {
        userChoice = modelView.promptForMemberSelection(memberDTOs, scanner);

        if (userChoice == 0) {
          // User chose to cancel.
          return -1;
        } else if (userChoice < 0 || userChoice > memberDTOs.size()) {
          throw new InputMismatchException("Invalid choice. Please select a valid option.");
        }

      } catch (InputMismatchException e) {
        scanner.nextLine();
        modelView.displayErrorMessage("\nInvalid input. Please choose again.");
      }
    }

    return userChoice - 1; // Adjust for 0-based index.
  }

  /**
   * Processes the deletion of a selected member after user confirmation.
   *
   * <p>
   * This method handles asking for confirmation from the user and deleting the
   * member if confirmed.
   * It also displays appropriate success or cancellation messages.
   * </p>
   *
   * @param member  the {@link Member} to be deleted.
   * @param scanner the {@link Scanner} to capture user input for confirmation.
   */
  private void processMemberDeletion(Member member, Scanner scanner) {
    // Ask for confirmation before deleting the member.
    boolean isConfirmed = modelView.confirmMemberDeletion(scanner);

    if (isConfirmed) {
      // Delete the member if confirmed.
      deleteMember(member);
      modelView.displayMessage("Member " + member.getName() + " was successfully deleted.");
    } else {
      // Deletion canceled.
      modelView.displayMessage("Deletion canceled.");
    }
  }
}
