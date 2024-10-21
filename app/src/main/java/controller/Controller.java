package controller;

import java.lang.StackWalker.Option;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import model.contract.ContractManager;
import model.item.ItemManager;
import model.item.Item;
import model.item.ItemCategory;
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

  /**
   * Handles a request from the user to create a new member.
   *
   * @param scanner Scanner for taking input.
   */
  public void handleCreateMember(Scanner scanner) {
    try {
      String name = modelView.promptForInfo("Enter a name: ", scanner);
      String email = modelView.promptForInfo("Enter an email: ", scanner);
      String phoneNumber = modelView.promptForInfo("Enter a phone number: ", scanner);
  
      memberManager.add(name, email, phoneNumber);
      modelView.displayMessage("\nMember was successfully created.");
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occured: " + e.getMessage());
    }
  }

  /**
   * Handles the request from the user to create a new item.
   *
   * @param memberId The ID of the current member
   * @param scanner Scanner for taking input
   */
  public void handleCreateItem(String memberId, Scanner scanner) {
    try {
      Member currentMember = memberManager.getMemberById(memberId).orElseThrow(
        () -> new MemberNotFoundException("Member with id " + memberId + " does not exist.")
      );

      String itemName = modelView.promptForInfo("Enter the name of the item", scanner);

      ItemCategory itemCategory;
      boolean keeprunning = true;
      while (keeprunning) {

        String categoryMenu = 
        "\nEnter the category of the item by writing the number in the list\n" +
        "1: Tool\n" + 
        "2: Vehicle\n" + 
        "3: Game\n" + 
        "4: Toy\n" +
        "5: Sport\n" +
        "6: Other\n\n" +
        "Press 0 to exit";

      int userChoice = Integer.parseInt(modelView.promptForInfo(
        categoryMenu,
        scanner
      ));

        switch (userChoice) {
          case 1:
            itemCategory = ItemCategory.TOOL;
            break;
          case 2:
            itemCategory = ItemCategory.VEHICLE;
            break;
          case 3:
            itemCategory = ItemCategory.GAME;
            break;
          case 4:
            itemCategory = ItemCategory.TOY;
            break;
          case 5:
            itemCategory = ItemCategory.SPORT;
            break;
          case 6:
            itemCategory = ItemCategory.OTHER;
            break;
          case 0:
            keeprunning = false;
            modelView.displayMessage("Exiting item creation...");
            return; // Break out of handle function
          default:
            break;
        }
      }

      String itemDescription = modelView.promptForInfo(
        "Enter the description of the item:\n", scanner);

      int costPerDay = 
        Integer.parseInt(
          modelView.promptForInfo("Enter the daily cost of the item:\n", scanner)
        );

      itemManager.add(itemName, itemCategory, itemDescription, costPerDay, currentMember);
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occured: " + e.getMessage());
    }
  }

  /**
   * Handles the request to create a contract. 
   *
   * @param memberId - The borrower's id.
   * @param scanner - The scanner to use for input.
   */
  public void handleCreateContract(String memberId, Scanner scanner) {
    try {
      ArrayList<Item> allItems = getAllItems();

      ArrayList<ItemDTO> itemDTOs = allItems.stream()
        .map(item -> new ItemDTO(
            item.getId(),
            item.getName(),
            item.getCategory(),
            item.getDescription(),
            item.getCreationDay(),
            item.getCostPerDay()
          ))
        .collect(Collectors.toCollection(ArrayList::new));

      int userChoice = modelView.promptForItemToBorrow(itemDTOs, scanner);

      // If the user chooses 0, break.
      if (userChoice == 0) {
        return;
      }

      // Get the member instance of borrower
      Member borrower = memberManager
        .getMemberById(memberId)
        .orElseThrow(
          () -> new MemberNotFoundException("Member with id " + memberId + " does not exist."
        )
      );

      // Get the chosen item from the array
      Item itemToBorrow = allItems.get(userChoice - 1);

      int startDay = Integer.parseInt(modelView.promptForInfo("What day would you like to start borrowing the item?", scanner));
      
      int endDay = Integer.parseInt(modelView.promptForInfo("What day would you like to stop borrowing the item?", scanner));

      // Get the member instance of lender
      Member lender = itemToBorrow.getOwner();


      // Create the contract
      contractManager.add(itemToBorrow, borrower, lender, startDay, endDay);
      modelView.displayMessage("Contract was created successfully");
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occured: " + e.getMessage());
    }
  }

  /**
   * Handles the request to retrieve and display full information about a member.
   * 
   * <p>
   * This method retrieves a list of all members, converts them into
   * {@link MemberDTO} objects,
   * allows the user to choose a member by selecting an index, and then displays
   * the selected
   * member's full details.
   * </p>
   */
  public void handleFullMemberInfo() {
    try {
      // Retrieve all members from the manager.
      ArrayList<Member> allMembers = getAllMembers();

      // Convert members to MemberDTOs.
      ArrayList<MemberDTO> memberDTOs = allMembers.stream()
          .map(member -> new MemberDTO(
              member.getId(),
              member.getName(),
              member.getEmail(),
              member.getPhoneNumber(),
              member.getCredits(),
              member.getCreationDay()))
          .collect(Collectors.toCollection(ArrayList::new));

      // Pass the MemberDTOs to the view for selection and get the user's choice.
      int userChoice = modelView.presentMembers(memberDTOs);

      // Get the selected MemberDTO based on the user's choice.
      MemberDTO selectedMemberDTO = memberDTOs.get(userChoice);

      // Pass the selected MemberDTO to the view for full presentation.
      modelView.presentFullMemberInfo(selectedMemberDTO);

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
}
