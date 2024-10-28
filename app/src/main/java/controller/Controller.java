package controller;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.stream.Collectors;
import model.contract.ContractManager;
import model.dto.ContractDto;
import model.dto.ItemDto;
import model.dto.MemberDto;
import model.dto.SimpleInfoDto;
import model.dto.VerboseInfoDto;
import model.exceptions.MemberNotFoundException;
import model.item.Item;
import model.item.ItemCategory;
import model.item.ItemManager;
import model.member.Member;
import model.member.MemberManager;
import model.time.Time;
import view.ModelView;

/**
 * The {@link Controller} class is responsible for handling the coordination
 * between the view and the model.
 * 
 * <p>
 * This class interacts with various managers ({@link ContractManager},
 * {@link ItemManager},
 * and {@link MemberManager}) to process requests from the view and return
 * appropriate data.
 * The {@link Time} class is also included for time-related functionalities.
 * </p>
 */
public class Controller {
  Time time;
  ContractManager contractManager;
  ItemManager itemManager;
  MemberManager memberManager;
  ModelView modelView;

  /**
   * Constructs a new {@link Controller} instance with the specified view,
   * managers, and time.
   * 
   * <p>
   * This constructor initializes the controller with the provided
   * {@link ModelView}, {@link ContractManager},
   * {@link ItemManager}, {@link MemberManager}, and {@link Time} instances,
   * allowing the controller to handle
   * business logic, data manipulation, and communication between the view and
   * model.
   * </p>
   *
   * @param modelView       the {@link ModelView} instance to interact with the
   *                        user interface.
   * @param contractManager the {@link ContractManager} responsible for managing
   *                        contract-related operations.
   * @param itemManager     the {@link ItemManager} responsible for managing
   *                        item-related operations.
   * @param memberManager   the {@link MemberManager} responsible for managing
   *                        member-related operations.
   * @param time            the {@link Time} instance for handling time-related
   *                        operations.
   */
  public Controller(ModelView modelView, ContractManager contractManager,
      ItemManager itemManager, MemberManager memberManager, Time time) {
    this.time = time;
    this.modelView = modelView;
    this.contractManager = contractManager;
    this.itemManager = itemManager;
    this.memberManager = memberManager;
  }

  /**
   * Handles a request from the user to create a new member.
   *
   * @param scanner Scanner for taking input.
   */
  public void handleCreateMember(Scanner scanner) {
    try {
      scanner.nextLine();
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
   * @param scanner  Scanner for taking input
   */
  public void handleCreateItem(String memberId, Scanner scanner) {
    try {
      Member currentMember = memberManager.getMemberById(memberId).orElseThrow(
          () -> new MemberNotFoundException("Member with id " + memberId + " does not exist."));

      scanner.nextLine();

      String itemName = modelView.promptForInfo("Enter the name of the item:", scanner);
      ItemCategory itemCategory = promptUserForItemCategory(scanner);
      if (itemCategory == null) {
        modelView.displayMessage("Exiting item creation...");
        return; // Exit if the user chose to exit
      }

      String itemDescription = modelView.promptForInfo(
          "Enter the description of the item:", scanner);

      int costPerDay;
      try {
        costPerDay = Integer.parseInt(modelView.promptForInfo("Enter the daily cost of the item:", scanner));
      } catch (NumberFormatException e) {
        modelView.displayErrorMessage("Invalid cost. Please enter a valid number.");
        return; // Exit if the cost is invalid
      }

      Member updatedMember = itemManager.add(itemName, itemCategory, itemDescription, costPerDay, currentMember);
      // Update member with credit reward
      memberManager.update(updatedMember);

      modelView.displayMessage("Item successfully created!");
    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage("Member not found: " + e.getMessage());
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles the request to create new item.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleCreateItem(Scanner scanner) {
    try {
      ArrayList<MemberDto> memberDtos = convertMembersToDtos(getAllMembers());
      modelView.displayMessage("Pick an owner of the item:\n");
      int ownerIndex = promptUserForMemberSelection(memberDtos, scanner);
      Member owner = getAllMembers().get(ownerIndex);

      handleCreateItem(owner.getId(), scanner);
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occured: " + e.getMessage());
    }
  }

  /**
   * Handles the request to create a contract.
   *
   * @param memberId - The borrower's id.
   * @param scanner  - The scanner to use for input.
   */
  public void handleCreateContract(String memberId, Scanner scanner) {
    try {
      ArrayList<Item> allItems = getAllItems();
      ArrayList<ItemDto> itemDtos = convertItemsToDtos(allItems);

      // Prompt the user to select an item to borrow.
      int userChoice = modelView.promptForItemToBorrow(itemDtos, scanner);

      // If the user chooses 0, cancel the process.
      if (userChoice == 0) {
        modelView.displayMessage("Action cancelled.");
        return;
      }

      // Check if userChoice is within the valid range.
      if (userChoice < 1 || userChoice > itemDtos.size()) {
        modelView.displayErrorMessage("Invalid item selection.");
        return;
      }

      // Get the member instance of borrower.
      Member borrower = memberManager
          .getMemberById(memberId)
          .orElseThrow(() -> new MemberNotFoundException("Member with id " + memberId + " does not exist."));

      // Get the chosen item from the array (adjust for zero-based index).
      Item itemToBorrow = allItems.get(userChoice - 1);

      // Get member instance of lender.
      String lenderId = itemToBorrow.getOwner().getId();
      Member lender = memberManager
        .getMemberById(lenderId)
        .orElseThrow(() -> new MemberNotFoundException("Member with id " + lenderId + " does not exist."));

      modelView.displayMessage("Today is day " + time.getDay());
      // Prompt for start day.
      String startDayInput = modelView.promptForInfo("What day would you like to start borrowing the item?", scanner);
      int startDay = Integer.parseInt(startDayInput);

      // Prompt for amount of days.
      String amountOfDaysInput = modelView.promptForInfo("How many days would you like to borrow the item?", scanner);
      int amountOfDays = Integer.parseInt(amountOfDaysInput);

      // Calculate the end day.
      int endDay = startDay + amountOfDays - 1;

      // Create the contract.
      ArrayList<Member> membersToUpdate = contractManager.add(itemToBorrow, borrower, lender, startDay, endDay);

      // Update the members with new credits.
      membersToUpdate.forEach(member -> memberManager.update(member));

      modelView.displayMessage("Contract was created successfully");
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles the creation from a contract, where the borrower is selected by the
   * user.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleCreateContract(Scanner scanner) {
    try {

      // Get the borrower
      ArrayList<MemberDto> memberDtos = convertMembersToDtos(getAllMembers());
      modelView.displayMessage("Pick a borrower");
      int borrowerIndex = promptUserForMemberSelection(memberDtos, scanner);
      Member borrower = getAllMembers().get(borrowerIndex);

      // Call other handleCreateContract method with extracted borrower id.
      handleCreateContract(borrower.getId(), scanner);

      // // Get the item
      // ArrayList<ItemDto> ItemDtos = convertItemsToDTOs(getAllItems());
      // int itemIndex = modelView.promptForItemToBorrow(ItemDtos, scanner);
      // Item chosenItem = getAllItems().get(itemIndex);

      // // Get the start and end day
      // int startDay = Integer.parseInt(modelView.promptForInfo("What is the start
      // day of the contract?\n", scanner));
      // int endDay = Integer.parseInt(modelView.promptForInfo("What is the end day of
      // the contract?\n", scanner));

      // contractManager.add(chosenItem, borrower, chosenItem.getOwner(), startDay,
      // endDay);
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occured: " + e.getMessage());
    }
  }

  /**
   * Handles the request to retrieve full information about a member by their ID.
   * 
   * <p>
   * This method retrieves a list of all members, prompts the user to select a
   * member,
   * and then presents the full information for the selected member.
   * </p>
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleFullMemberInfo(Scanner scanner) {
    try {
      // Retrieve all members from the manager.
      ArrayList<Member> allMembers = getAllMembers();

      ArrayList<MemberDto> memberDtos = convertMembersToDtos(allMembers);
      int userChoice = modelView.promptForMemberSelection(memberDtos, scanner);

      if (userChoice == 0) {
        return;
      }

      MemberDto selectedMember = memberDtos.get(userChoice - 1); // Convert 1-based index to 0-based.

      modelView.presentFullMemberInfo(selectedMember);

    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles the process of updating a member's information based on user input.
   * This method displays a menu allowing the user to update the member's name,
   * email, or phone number. The method will continue to prompt the user for
   * updates until they choose to exit.
   *
   * @param id      The unique identifier of the member to be updated.
   * @param scanner The Scanner object used to receive input from the user.
   */
  public void handleUpdateMember(String id, Scanner scanner) {
    try {
      String choiceUpdateMenu = "1. Update name\n"
          + "2. Update email\n"
          + "3. Update phone number\n"
          + "0. Exit\n";

      memberManager.getMemberById(id).ifPresent(member -> {
        boolean keepRunning = true;
        while (keepRunning) {
          try {

            String userInput = modelView.promptForInfo(choiceUpdateMenu, scanner);
            int choice = Integer.parseInt(userInput);

            switch (choice) {
              case 1:
                String newName = modelView.promptForInfo("Enter name:", scanner);
                member.setName(newName);
                break;
              case 2:
                String nameEmail = modelView.promptForInfo("Enter email:", scanner);
                member.setEmail(nameEmail);
                break;
              case 3:
                String newPhoneNumber = modelView.promptForInfo("Enter phone number:", scanner);
                member.setPhoneNumber(newPhoneNumber);
                break;
              case 0:
                keepRunning = false;
                break;
              default:
                modelView.displayErrorMessage("Please choose a valid option (0-3).");
            }
          } catch (NumberFormatException e) {
            modelView.displayErrorMessage("Invalid value.");
            scanner.next();
          } catch (IllegalArgumentException e) {
            modelView.displayErrorMessage("\n" + e.getMessage());
            scanner.next();
          }
        }
      });
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Initiates the member selection process for updating a member's information.
   * This method displays a list of all members and prompts the user to select
   * a member by their index. Once a member is selected, the method calls
   * {@link #handleUpdateMember(String, Scanner)} to handle the update process.
   * The process will continue until a valid member is selected or the user
   * chooses
   * to exit.
   *
   * @param scanner The Scanner object used for capturing user input.
   */
  public void handleUpdateMember(Scanner scanner) {
    try {
      while (true) {
        try {
          ArrayList<Member> members = getAllMembers();
          ArrayList<MemberDto> memberDtos = convertMembersToDtos(members);
          int userInput = modelView.promptForMemberSelection(memberDtos, scanner);

          if (userInput > members.size() || userInput < 0) {
            modelView.displayErrorMessage("Invalid selection. Please select a valid member.");
            continue;
          }

          if (userInput == 0) {
            return;
          }

          handleUpdateMember(members.get(userInput - 1).getId(), scanner);

          return;
        } catch (InputMismatchException e) {
          modelView.displayErrorMessage("Please enter a valid number.");
          scanner.next();
        }
      }
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles updating an item for a specific member.
   * 
   * <p>
   * This method prompts the user to update the details of an item owned by a
   * specific member. It first retrieves the items of the member, allows the user
   * to select an item, and then prompts for the new details (name, category,
   * description, costPerDay). If left blank, the field is not updated.
   * </p>
   *
   * @param memberId The ID of the member whose item is being updated.
   * @param scanner  The {@link Scanner} object to capture user input.
   */
  public void handleUpdateItem(String memberId, Scanner scanner) {
    try {
      Member member = memberManager.getMemberById(memberId)
          .orElseThrow(() -> new MemberNotFoundException("Member with ID " + memberId + " not found."));

      // Retrieve the items and prompt the user to select one for updating.
      ArrayList<Item> ownedItems = itemManager.getItemsOfMember(member);
      ArrayList<ItemDto> itemDtos = convertItemsToDtos(ownedItems);
      int itemIndex = modelView.promptForItemSelection(itemDtos, scanner) - 1;

      if (itemIndex < 0 || itemIndex >= ownedItems.size()) {
        modelView.displayErrorMessage("Invalid item selection.");
        return;
      }

      Item selectedItem = ownedItems.get(itemIndex);

      String newName = modelView.promptForInfo("Enter new name (leave blank to keep current): ", scanner);
      ItemCategory newCategory = promptUserForItemCategory(scanner);
      String newDescription = modelView.promptForInfo("Enter new description (leave blank to keep current): ", scanner);
      String costInput = modelView.promptForInfo("Enter new cost per day (leave blank to keep current): ", scanner);
      Integer newCostPerDay = costInput.isBlank() ? null : Integer.parseInt(costInput);

      updateItem(selectedItem, newName, newCategory, newDescription, newCostPerDay);
      modelView.displayMessage("Item was updated successfully.");

    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage("Member not found: " + e.getMessage());
    } catch (NumberFormatException e) {
      modelView.displayErrorMessage("Invalid cost per day value. Please enter a valid integer.");
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles updating an item for admin users.
   *
   * <p>
   * This method allows an admin to update any item in the system. It first
   * prompts the admin to select an item from the list of all items, and then
   * asks for the new details (name, category, description, costPerDay). If left
   * blank, the field is not updated.
   * </p>
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleUpdateItem(Scanner scanner) {
    try {
      // Retrieve all items and prompt the admin to select one for updating.
      ArrayList<Item> allItems = getAllItems();
      ArrayList<ItemDto> itemDtos = convertItemsToDtos(allItems);
      int itemIndex = modelView.promptForItemSelection(itemDtos, scanner) - 1;

      if (itemIndex < 0 || itemIndex >= allItems.size()) {
        modelView.displayErrorMessage("Invalid item selection.");
        return;
      }

      Item selectedItem = allItems.get(itemIndex);

      String newName = modelView.promptForInfo("Enter new name (leave blank to keep current): ", scanner);
      ItemCategory newCategory = promptUserForItemCategory(scanner);
      String newDescription = modelView.promptForInfo("Enter new description (leave blank to keep current): ", scanner);
      String costInput = modelView.promptForInfo("Enter new cost per day (leave blank to keep current): ", scanner);
      Integer newCostPerDay = costInput.isBlank() ? null : Integer.parseInt(costInput);

      updateItem(selectedItem, newName, newCategory, newDescription, newCostPerDay);
      modelView.displayMessage("Item was updated successfully.");

    } catch (NumberFormatException e) {
      modelView.displayErrorMessage("Invalid cost per day value. Please enter a valid integer.");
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
      // Fetch the list of SimpleInfoDtos by calling the private method.
      ArrayList<SimpleInfoDto> simpleInfoDtos = getSimpleMemberInfo();

      // Pass the DTOs to the view for presentation.
      modelView.presentSimpleMemberInfo(simpleInfoDtos);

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
      // Fetch the list of VerboseInfoDtos by calling the private method.
      ArrayList<VerboseInfoDto> verboseInfoDtos = getVerboseMemberInfo();

      // Pass the DTOs to the view for presentation.
      modelView.presentVerboseMemberInfo(verboseInfoDtos);

    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occurred: " + e.getMessage());
    }
  }

  /**
   * Handles the request from the suer to advance day.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleAdvanceDay(Scanner scanner) {
    try {
      int numberOfDays = Integer.parseInt(
          modelView.promptForInfo(
              "How many days would you like to advance?\n",
              scanner));
      time.advanceDay(numberOfDays);
      modelView.displayMessage("Days successfully incremented to " + time.getDay());
    } catch (Exception e) {
      modelView.displayErrorMessage("An unexpected error occured: " + e.getMessage());
    }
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

      // Convert members to MemberDtos.
      ArrayList<MemberDto> memberDtos = convertMembersToDtos(allMembers);

      // Prompt the user for a member selection.
      int memberIndex = promptUserForMemberSelection(memberDtos, scanner);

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

  /**
   * Updates the details of an {@link Item} object.
   * 
   * <p>
   * This method is responsible for passing the updated details of an item to the
   * {@link ItemManager}. If a field is provided (name, category, description, or
   * costPerDay),
   * it will update that specific field; if not, it will retain the current value.
   * The {@link ItemManager} validates and applies the changes.
   * </p>
   *
   * @param item        The {@link Item} object to be updated.
   * @param name        The new name for the item. If null or blank, the name is
   *                    not updated.
   * @param category    The new {@link ItemCategory} for the item. If null, the
   *                    category is not updated.
   * @param description The new description for the item. If null or blank, the
   *                    description is not updated.
   * @param costPerDay  The new cost per day for borrowing the item. If null, the
   *                    costPerDay is not updated.
   */
  private void updateItem(Item item, String name, ItemCategory category, String description, Integer costPerDay) {
    itemManager.update(item, name, category, description, costPerDay);
  }

  /**
   * Retrieves the simple information of all members and returns an ArrayList of
   * SimpleInfoDtos.
   *
   * @return an ArrayList of SimpleInfoDto objects containing the basic member
   *         information.
   */
  private ArrayList<SimpleInfoDto> getSimpleMemberInfo() {

    // Retrieve all members and convert to SimpleInfoDtos.
    return getAllMembers().stream()
        .map(member -> new SimpleInfoDto(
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
   * Returns an ArrayList of VerboseInfoDto objects.
   *
   * @return an ArrayList of VerboseInfoDto objects containing detailed member
   *         information.
   */
  private ArrayList<VerboseInfoDto> getVerboseMemberInfo() {

    // Retrieve all members and convert to VerboseInfoDtos.
    return getAllMembers().stream()
        .map(member -> {
          // Create the VerboseInfoDto for the member.
          VerboseInfoDto verboseInfoDto = new VerboseInfoDto(
              member.getId(),
              member.getName(),
              member.getEmail(),
              member.getPhoneNumber(),
              member.getCredits(),
              member.getCreationDay());

          // Retrieve the member's owned items.
          ArrayList<Item> ownedItems = itemManager.getItemsOfMember(member);

          // For each owned item, create an ItemDto and check for an active contract.
          for (Item item : ownedItems) {
            ItemDto itemDto = new ItemDto(
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getDescription(),
                item.getCreationDay(),
                item.getCostPerDay());

            // Retrieve the active contract, if any, and set it on the ItemDto.
            contractManager.getActiveContractOfItem(item).ifPresentOrElse(contract -> {
              ContractDto contractDto = new ContractDto(
                  contract.getBorrower().getName(),
                  contract.getStartDay(),
                  contract.getEndDay());
              itemDto.setActiveContract(contractDto);
            }, () -> {
              // Handle the case when there is no active contract.
              itemDto.setActiveContract(null);
            });

            // Add the item to the VerboseInfoDto.
            verboseInfoDto.getItems().add(itemDto);
          }

          return verboseInfoDto;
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
   * Converts a list of {@link Member} objects to a list of {@link MemberDto}
   * objects.
   *
   * @param allMembers the list of {@link Member} objects to be converted.
   * @return an {@link ArrayList} of {@link MemberDto} objects.
   */
  private ArrayList<MemberDto> convertMembersToDtos(ArrayList<Member> allMembers) {
    return allMembers.stream()
        .map(member -> new MemberDto(
            member.getId(),
            member.getName(),
            member.getEmail(),
            member.getPhoneNumber(),
            member.getCredits(),
            member.getCreationDay()))
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Converts a list of {@link Item} objects to a list of {@link ItemDto} objects.
   *
   * <p>
   * This method iterates over the provided list of {@link Item} objects, and
   * for each item, creates an {@link ItemDto} object containing the necessary
   * fields to represent the item in the view. The resulting {@link ArrayList} of
   * {@link ItemDto}s is returned for use in the view or other operations.
   * </p>
   *
   * @param allItems The list of {@link Item} objects to be converted.
   * @return An {@link ArrayList} of {@link ItemDto} objects representing the
   *         items.
   */
  private ArrayList<ItemDto> convertItemsToDtos(ArrayList<Item> allItems) {
    ArrayList<ItemDto> itemDtos = allItems.stream()
        .map(item -> new ItemDto(
            item.getId(),
            item.getName(),
            item.getCategory(),
            item.getDescription(),
            item.getCreationDay(),
            item.getCostPerDay()))
        .collect(Collectors.toCollection(ArrayList::new));
    return itemDtos;
  }

  /**
   * Prompts the user to select a member from the provided list of
   * {@link MemberDto}s.
   *
   * @param memberDtos the list of {@link MemberDto} objects to display for
   *                   selection.
   * @param scanner    the {@link Scanner} to capture user input.
   * @return the index of the selected member in the list, or -1 if the selection
   *         is invalid.
   */
  private int promptUserForMemberSelection(ArrayList<MemberDto> memberDtos, Scanner scanner) {
    int userChoice = -1;

    // Loop until a valid choice is made.
    while (userChoice < 0 || userChoice > memberDtos.size()) {
      try {
        userChoice = modelView.promptForMemberSelection(memberDtos, scanner);

        if (userChoice == 0) {
          // User chose to cancel.
          return -1;
        } else if (userChoice < 0 || userChoice > memberDtos.size()) {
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
   * Prompts the user to choose an item category.
   *
   * @param scanner Scanner for taking input
   * @return The chosen ItemCategory, or null if the user chooses to exit
   */
  private ItemCategory promptUserForItemCategory(Scanner scanner) {
    ItemCategory itemCategory = ItemCategory.OTHER;
    boolean keepRunning = true;

    while (keepRunning) {
      String categoryMenu = "\nEnter the category of the item by writing the number in the list\n"
          + "1: Tool\n"
          + "2: Vehicle\n"
          + "3: Game\n"
          + "4: Toy\n"
          + "5: Sport\n"
          + "6: Other\n\n"
          + "Press 0 to exit";

      int userChoice;
      try {
        userChoice = Integer.parseInt(modelView.promptForInfo(categoryMenu, scanner));
      } catch (NumberFormatException e) {
        modelView.displayMessage("Invalid input. Please enter a number.\n");
        continue; // Go back to the beginning of the loop
      }

      switch (userChoice) {
        case 1:
          itemCategory = ItemCategory.TOOL;
          keepRunning = false;
          break;
        case 2:
          itemCategory = ItemCategory.VEHICLE;
          keepRunning = false;
          break;
        case 3:
          itemCategory = ItemCategory.GAME;
          keepRunning = false;
          break;
        case 4:
          itemCategory = ItemCategory.TOY;
          keepRunning = false;
          break;
        case 5:
          itemCategory = ItemCategory.SPORT;
          keepRunning = false;
          break;
        case 6:
          itemCategory = ItemCategory.OTHER;
          keepRunning = false;
          break;
        case 0:
          return null; // User chose to exit
        default:
          modelView.displayMessage("Invalid choice. Please try again.\n");
          break;
      }
    }
    return itemCategory;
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
