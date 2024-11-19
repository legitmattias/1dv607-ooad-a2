package controller;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.stream.Collectors;
import model.contract.Contract;
import model.contract.ContractManager;
import model.database.MockDatabase;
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
import view.ItemCategorySelection;
import view.MemberProperty;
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
public class Controller implements SystemController {
  private Time time;
  private ContractManager contractManager;
  private ItemManager itemManager;
  private MemberManager memberManager;
  private ModelView modelView;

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
   * @param modelView the {@link ModelView} instance to interact with the
   *                  user interface.
   */
  public Controller(ModelView modelView, MockDatabase mockDatabase) {
    this.time = new Time();
    this.modelView = modelView;
    this.contractManager = new ContractManager(time.getDay(), mockDatabase);
    this.itemManager = new ItemManager(time.getDay(), mockDatabase);
    this.memberManager = new MemberManager(time.getDay(), mockDatabase);
    time.addObserver(memberManager);
    time.addObserver(itemManager);
    time.addObserver(contractManager);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void handleCreateMember(Scanner scanner) {
    try {
      scanner.nextLine();
      String name = modelView.promptForMemberName(scanner);
      String email = modelView.promptForMemberEmail(scanner);
      String phoneNumber = modelView.promptForMemberPhoneNumber(scanner);

      memberManager.add(name, email, phoneNumber);
      modelView.showSuccess();
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  public void handleCreateItem(String memberId, Scanner scanner) {
    try {
      final Member currentMember = memberManager.getMemberById(memberId).orElseThrow(
          () -> new MemberNotFoundException());

      scanner.nextLine();

      String itemName = modelView.promptForItemName(scanner);
      ItemCategory itemCategory = promptForItemCategory(scanner);
      if (itemCategory == null) {
        modelView.returnToMainMenu();
        return;
      }

      String itemDescription = modelView.promptForItemDescription(scanner);

      int costPerDay;
      try {
        costPerDay = modelView.promptForItemDailyCost(scanner);
      } catch (NumberFormatException e) {
        modelView.showInvalidInput();
        return; // Exit if the cost is invalid
      }

      Member updatedMember = itemManager.add(itemName, itemCategory, itemDescription, costPerDay, currentMember);
      // Update member with credit reward
      memberManager.update(updatedMember);

      modelView.showSuccess();
    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage(e.getMessage());
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  public void handleCreateItem(Scanner scanner) {
    try {
      ArrayList<MemberDto> memberDtos = convertMembersToDtos(getAllMembers());
      int ownerIndex = promptUserForMemberSelection(memberDtos, scanner);
      Member owner = getAllMembers().get(ownerIndex);

      handleCreateItem(owner.getId(), scanner);
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  public void handleCreateContract(String memberId, Scanner scanner) {
    try {
      ArrayList<Item> allItems = getAllItems();
      ArrayList<ItemDto> itemDtos = convertItemsToDtos(allItems);

      // Prompt the user to select an item to borrow.
      int userChoice = modelView.promptForItemToBorrow(itemDtos, scanner);

      // If the user chooses 0, cancel the process.
      if (userChoice == 0) {
        modelView.returnToMainMenu();
        return;
      }

      // Check if userChoice is within the valid range.
      if (userChoice < 1 || userChoice > itemDtos.size()) {
        modelView.showInvalidInput();
        return;
      }

      // Get the member instance of borrower.
      Member borrower = memberManager
          .getMemberById(memberId)
          .orElseThrow(() -> new MemberNotFoundException());

      // Get the chosen item from the array (adjust for zero-based index).
      Item itemToBorrow = allItems.get(userChoice - 1);

      // Get member instance of lender.
      String lenderId = itemToBorrow.getOwner().getId();
      Member lender = memberManager
          .getMemberById(lenderId)
          .orElseThrow(() -> new MemberNotFoundException());

      modelView.displayCurrentDay(time.getDay());
      // Prompt for start day.
      int startDay = modelView.promptForContractStartDay(scanner);

      // Prompt for amount of days.
      int amountOfDays = modelView.promptForContractAmountOfDays(scanner);

      // Calculate the end day.
      int endDay = startDay + amountOfDays - 1;

      // Create the contract.
      ArrayList<Member> membersToUpdate = contractManager.add(itemToBorrow, borrower, lender, startDay, endDay);

      // Update the members with new credits.
      membersToUpdate.forEach(member -> memberManager.update(member));

      modelView.showSuccess();
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  public void handleCreateContract(Scanner scanner) {
    try {

      // Get the borrower
      ArrayList<MemberDto> memberDtos = convertMembersToDtos(getAllMembers());
      int borrowerIndex = promptUserForMemberSelection(memberDtos, scanner);
      Member borrower = getAllMembers().get(borrowerIndex);

      // Call other handleCreateContract method with extracted borrower id.
      handleCreateContract(borrower.getId(), scanner);
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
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
      modelView.displayErrorMessage(e.getMessage());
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
      memberManager.getMemberById(id).ifPresent(member -> {
        boolean keepRunning = true;
        while (keepRunning) {
          try {

            MemberProperty memberProperty = modelView.promptForMemberProperty(scanner);

            switch (memberProperty) {
              case NAME:
                String newName = modelView.promptForMemberName(scanner);
                member.setName(newName);
                memberManager.update(member);
                break;
              case EMAIL:
                String nameEmail = modelView.promptForMemberEmail(scanner);
                member.setEmail(nameEmail);
                memberManager.update(member);
                break;
              case PHONENUMBER:
                String newPhoneNumber = modelView.promptForMemberPhoneNumber(scanner);
                member.setPhoneNumber(newPhoneNumber);
                memberManager.update(member);
                break;
              case EXIT:
                keepRunning = false;
                break;
              default:
                modelView.showInvalidInput();
            }
          } catch (NumberFormatException e) {
            modelView.showInvalidInput();
            scanner.next();
          } catch (IllegalArgumentException e) {
            modelView.displayErrorMessage(e.getMessage());
            scanner.next();
          }
        }
      });
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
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
            modelView.showInvalidInput();
            continue;
          }

          if (userInput == 0) {
            return;
          }
          handleUpdateMember(members.get(userInput - 1).getId(), scanner);

          return;
        } catch (InputMismatchException e) {
          modelView.showInvalidInput();
          scanner.next();
        }
      }
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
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
          .orElseThrow(() -> new MemberNotFoundException());

      // Retrieve the items and prompt the user to select one for updating.
      ArrayList<Item> ownedItems = itemManager.getItemsOfMember(member);
      ArrayList<ItemDto> itemDtos = convertItemsToDtos(ownedItems);
      int itemIndex = modelView.promptForItemSelection(itemDtos, scanner) - 1;

      if (itemIndex < 0 || itemIndex >= ownedItems.size()) {
        modelView.showInvalidInput();
        return;
      }

      Item selectedItem = ownedItems.get(itemIndex);

      String newName = modelView.promptForItemNewName(scanner);
      ItemCategory newCategory = promptForItemCategory(scanner);
      if (newCategory == null) {
        modelView.returnToMainMenu();
        return;
      }
      String newDescription = modelView.promptForItemNewDescription(scanner);
      String costInput = modelView.promptForItemNewDailyCost(scanner);
      Integer newCostPerDay = costInput.isBlank() ? null : Integer.parseInt(costInput);

      updateItem(selectedItem, newName, newCategory, newDescription, newCostPerDay);
      modelView.showSuccess();

    } catch (MemberNotFoundException e) {
      modelView.displayErrorMessage(e.getMessage());
    } catch (NumberFormatException e) {
      modelView.showInvalidInput();
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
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
        modelView.showInvalidInput();
        return;
      }

      Item selectedItem = allItems.get(itemIndex);

      String newName = modelView.promptForItemNewName(scanner);
      ItemCategory newCategory = promptForItemCategory(scanner);
      if (newCategory == null) {
        modelView.returnToMainMenu();
        return;
      }
      String newDescription = modelView.promptForItemNewDescription(scanner);
      String costInput = modelView.promptForItemNewDailyCost(scanner);
      Integer newCostPerDay = costInput.isBlank() ? null : Integer.parseInt(costInput);

      updateItem(selectedItem, newName, newCategory, newDescription, newCostPerDay);
      modelView.showSuccess();

    } catch (NumberFormatException e) {
      modelView.showInvalidInput();
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void handleSimpleMemberInfo() {
    try {
      // Fetch the list of SimpleInfoDtos by calling the private method.
      ArrayList<SimpleInfoDto> simpleInfoDtos = getSimpleMemberInfo();

      // Pass the DTOs to the view for presentation.
      modelView.presentSimpleMemberInfo(simpleInfoDtos);

    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void handleVerboseMemberInfo() {
    try {
      // Fetch the list of VerboseInfoDtos by calling the private method.
      ArrayList<VerboseInfoDto> verboseInfoDtos = getVerboseMemberInfo();

      // Pass the DTOs to the view for presentation.
      modelView.presentVerboseMemberInfo(verboseInfoDtos);

    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void handleAdvanceDay(Scanner scanner) {
    try {
      modelView.displayCurrentDay(time.getDay());
      int numberOfDays = modelView.promptForNumberOfDaysToAdvance(scanner);
      time.advanceDay(numberOfDays);
      modelView.showSuccess();
      modelView.displayCurrentDay(time.getDay());
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void handleDeleteMember(String memberId, Scanner scanner) {
    try {
      // Attempt to delete the member with the given ID.
      deleteCurrentUser(memberId, scanner);

      // Inform the view that the member was deleted successfully.
      modelView.showSuccess();
    } catch (MemberNotFoundException e) {
      // Handle the case where the member with the provided ID is not found.
      modelView.displayErrorMessage(e.getMessage());
    } catch (Exception e) {
      // Handle any unexpected exceptions.
      modelView.displayErrorMessage(e.getMessage());
    }
  }

  /**
   * {@inheritDoc}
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
      modelView.displayErrorMessage(e.getMessage());
    } catch (Exception e) {
      modelView.displayErrorMessage(e.getMessage());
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
                  contract.getEndDay(),
                  contract.getStatus()
                );
              itemDto.setActiveContract(contractDto);
            }, () -> {
              // Handle the case when there is no active contract.
              itemDto.setActiveContract(null);
            });

            // Add the item to the VerboseInfoDto.
            verboseInfoDto.addItem(itemDto);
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
        .orElseThrow(() -> new MemberNotFoundException());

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
        modelView.showInvalidInput();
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
  private ItemCategory promptForItemCategory(Scanner scanner) {
    while (true) {
      ItemCategorySelection userChoice = modelView.promptForItemCategorySelection(scanner);
      switch (userChoice) {
        case TOOL:
          return ItemCategory.TOOL;
        case VEHICLE:
          return ItemCategory.VEHICLE;
        case GAME:
          return ItemCategory.GAME;
        case TOY:
          return ItemCategory.TOY;
        case SPORT:
          return ItemCategory.SPORT;
        case OTHER:
          return ItemCategory.OTHER;
        case EXIT:
          return null;
        default:
          modelView.showInvalidInput();
          break;
      }
    }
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
      modelView.showSuccess();
    } else {
      // Deletion canceled.
      modelView.returnToMainMenu();
    }
  }

  @Override
  public void handleListItems(Scanner scanner) {
    ArrayList<Item> allItems = getAllItems();
    ArrayList<ItemDto> itemDtos = convertItemsToDtos(allItems);

    while (true) {
      try {
        int userChoice = modelView.promptForItemSelection(itemDtos, scanner) - 1;
        
        if (userChoice == -1) {
          modelView.returnToMainMenu();
          return;
        }

        ItemDto selectedItemDto = itemDtos.get(userChoice);
        Item selectedItem = itemManager.getItemById(selectedItemDto.getId()).orElseThrow();
        
        // Put together arraylists of contracts
        ArrayList<Contract> allContracts = contractManager.getContractsOfItem(selectedItem);

        ArrayList<ContractDto> allContractDtos = convertContractsToDtos(allContracts);
        modelView.presentItemInfo(allContractDtos, selectedItemDto);
        return;
      } catch (IndexOutOfBoundsException | NoSuchElementException e) {
        scanner.nextLine();
        modelView.showInvalidInput();
      } catch (Exception e) {
        modelView.displayErrorMessage(e.getMessage());
      }
    }
  }

  private ArrayList<ContractDto> convertContractsToDtos(ArrayList<Contract> contracts) {
    return contracts.stream()
        .map(contract -> new ContractDto(
            contract.getBorrower().getName(),
            contract.getStartDay(),
            contract.getEndDay(),
            contract.getStatus()))
        .collect(Collectors.toCollection(ArrayList::new));
  }
}
