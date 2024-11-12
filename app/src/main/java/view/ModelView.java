package view;

import java.util.ArrayList;
import java.util.Scanner;
import model.dto.ContractDto;
import model.dto.ItemDto;
import model.dto.MemberDto;
import model.dto.SimpleInfoDto;
import model.dto.VerboseInfoDto;

/**
 * Represents a ModelView.
 */
public class ModelView {

  /**
   * Presents the properties of a MemberDto object to the user.
   *
   * @param info The MemberDto Info object.
   */
  public void presentFullMemberInfo(MemberDto info) {
    System.out.println("ID: " + info.getId());
    System.out.println("Name: " + info.getName());
    System.out.println("Email" + info.getEmail());
    System.out.println("Phone number: " + info.getPhoneNumber());
    System.out.println("Credits: " + info.getCredits());
    System.out.println("Creation day: " + info.getCreationDay());
  }

  /**
   * Formats and presents simple member information to the user.
   *
   * @param simpleInfoList An array of SimpleInfoDto.
   */
  public void presentSimpleMemberInfo(ArrayList<SimpleInfoDto> simpleInfoList) {
    int counter = 1;
    for (SimpleInfoDto info : simpleInfoList) {
      System.out.println(counter);
      System.out.println("    Name: " + info.getName());
      System.out.println("    Email: " + info.getEmail());
      System.out.println("    Credits: " + info.getCredits());
      System.out.println("    Number of items: " + info.getNumberOfItems());
      System.out.println("____________________________");
      counter++;
    }
  }

  /**
   * Formats and presents verbose member information to the user.
   *
   * @param verboseInfoList The list of VerboseInfoDtos.
   */
  public void presentVerboseMemberInfo(ArrayList<VerboseInfoDto> verboseInfoList) {
    int counter = 1;
    for (VerboseInfoDto info : verboseInfoList) {
      System.out.println(counter);
      System.out.println("  Name: " + info.getName());
      System.out.println("  Email: " + info.getEmail());
      System.out.println("  Current credits: " + info.getCredits());
      System.out.println("  Items:");
      listItemsInVerbose(info.getItems());
      System.out.println("____________________________");

      counter++;
    }
  }

  /**
   * Displays detailed information for each item in the provided list of
   * {@link ItemDto} objects.
   *
   * <p>
   * This method iterates through the list of items and prints the name, category,
   * and description of each item. It also displays information about the item's
   * current active contract, including the borrower's name, start day, and end
   * day.
   * </p>
   *
   * @param items the list of {@link ItemDto} objects to be displayed in verbose
   *              format.
   */
  private void listItemsInVerbose(ArrayList<ItemDto> items) {
    for (ItemDto item : items) {
      System.out.println("    Item name: " + item.getName());
      System.out.println("    Item category: " + item.getCategory());
      System.out.println("    Description: " + item.getDescription());

      ContractDto contract = item.getActiveContract();
      if (contract != null) {
        System.out.println("    Current contract:");
        System.out.println("        Borrower name: " + contract.getBorrowerName());
        System.out.println("        Start day: " + contract.getStartDay());
        System.out.println("        End day: " + contract.getEndDay());
      } else {
        System.out.println("    No active contract for this item.");
      }
    }
  }

  /**
   * Prints out all members and returns an index.
   *
   * @param members A list of members.
   * @returns An integer representing the chosen member.
   */
  public int promptForMemberSelection(ArrayList<MemberDto> members, Scanner scanner) {
    int counter = 1;
    for (MemberDto member : members) {
      System.out.println(counter + ":");
      System.out.println("  Name: " + member.getName());
      System.out.println("  Email: " + member.getEmail());
      System.out.println("____________________________");
      counter++;
    }

    System.out.print("\nChoose a member (Press 0 to cancel): ");

    return scanner.nextInt();
  }

  /**
   * Returns an integer representing the chosen item index.
   * List starts counting at 1.
   *
   * @param items   An ArrayList of ItemDto's
   * @param scanner A scanner used for input.
   * @return The input value.
   */
  public int promptForItemSelection(ArrayList<ItemDto> items, Scanner scanner) {
    int counter = 1;
    System.out.println("\n");
    for (ItemDto item : items) {
      System.out.println(counter + ":");
      System.out.println("  Name: " + item.getName());
      System.out.println("  Category: " + item.getCategory());
      System.out.println("____________________________");
      counter++;
    }

    System.out.println("\nChoose an item.\n Press 0 to cancel.");

    return scanner.nextInt();
  }

  /**
   * Asks the user if they are sure to delete the member, yes or no.
   *
   * @return True if deletion is confirmed.
   */
  public boolean confirmMemberDeletion(Scanner scanner) {
    System.out.println("Are you sure you want to delete current member? y/n");
    String input = scanner.next();
    return input.equals("y") || input.equals("Y");
  }

  /**
   * Prompts the user with a question about what member that should be deleted.
   *
   * @param members - The list of MemberDtos.
   * @return An integer representing the index of the member to be deleted.
   */
  public int promptForMemberDeletion(ArrayList<MemberDto> members, Scanner scanner) {
    System.out.println("What member would you like to delete?");
    int counter = 1;

    for (MemberDto member : members) {
      System.out.println(counter + ":");
      System.out.println("    Name: " + member.getName());
      System.out.println("    Email: " + member.getEmail());
      System.out.println("____________________________");
    }

    System.out.println("\n Press 0 to cancel.");

    return scanner.nextInt();
  }

  /**
   * Prompts the user with a question of how many days to advance.
   *
   * @return An integer that equals the amount of days to increment with.
   */
  public int promptForAdvanceDay(Scanner scanner) {
    System.out.println("How many days do you want to advance?");
    return scanner.nextInt();
  }

  /**
   * Prompts a question to the user about what item the user owuld like to borrow.
   * Displays a list of all items.
   *
   * @param items A list of ItemDto's
   * @return An integer representing the index of the item to borrow.
   */
  public int promptForItemToBorrow(ArrayList<ItemDto> items, Scanner scanner) {
    System.out.println("What item would you like to borrow?");
    int counter = 1;
    for (ItemDto item : items) {
      System.out.println(counter + ": ");
      System.out.println("    Name: " + item.getName());
      System.out.println("    Description: " + item.getDescription());
      System.out.println("    Cost per day: " + item.getCostPerDay());
      System.out.println("____________________________");
      counter++;
    }

    System.out.println("\n Press 0 to cancel.");

    int userChoice = scanner.nextInt();
    scanner.nextLine();
    return userChoice;
  }

  /**
   * Displays an error message to the user.
   *
   * @param message The message to be displayed.
   */
  public void displayErrorMessage(String message) {
    System.out.println("An error occured: " + message);
  }

  public void showSuccess() {
    System.out.println("Success!");
  }

  public void returnToMainMenu() {
    System.out.println("Returning to main menu.");
  }

  public void showInvalidInput() {
    System.out.println("Invalid input.");
  }

  /**
   * Prompts for the member's name.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The member's name as a string.
   */
  public String promptForMemberName(Scanner scanner) {
    return promptForStringInput("Enter name: ", scanner);
  }

  /**
   * Prompts for the member's email.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The member's email as a string.
   */
  public String promptForMemberEmail(Scanner scanner) {
    return promptForStringInput("Enter email: ", scanner);
  }

  /**
   * Prompts for the member's phone number.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The member's phone number as a string.
   */
  public String promptForMemberPhoneNumber(Scanner scanner) {
    return promptForStringInput("Enter phone number: ", scanner);
  }

  /**
   * Prompts for the item's name.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The item's name as a string.
   */
  public String promptForItemName(Scanner scanner) {
    return promptForStringInput("Enter item name: ", scanner);
  }

  /**
   * Prompts for the item's new name.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The item's new name as a string.
   */
  public String promptForItemNewName(Scanner scanner) {
    scanner.nextLine();
    return promptForStringInput("Enter new item name (leave blank to keep current): ", scanner);
  }

  /**
   * Prompts for the item's description.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The item's description as a string.
   */
  public String promptForItemDescription(Scanner scanner) {
    return promptForStringInput("Enter item description: ", scanner);
  }

  /**
   * Prompts for the item's new description.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The item's new description as a string.
   */
  public String promptForItemNewDescription(Scanner scanner) {
    return promptForStringInput("Enter new item description (leave blank to keep current): ", scanner);
  }

  /**
   * Prompts for the item's daily cost.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The item's daily cost as an integer.
   */
  public int promptForItemDailyCost(Scanner scanner) {
    return promptForIntInput("Enter cost per day: ", scanner);
  }

  /**
   * Prompts for the item's new daily cost.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The item's new daily cost as an integer.
   */
  public String promptForItemNewDailyCost(Scanner scanner) {
    return promptForStringInput("Enter new cost per day (leave blank to keep current): ", scanner);
  }

  /**
   * Prompts for the contract's start day.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The contract's start day as an integer.
   */
  public int promptForContractStartDay(Scanner scanner) {
    return promptForIntInput("Enter the start day for the contract: ", scanner);
  }

  /**
   * Prompts for the number of days the contract will be in effect.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The number of days for the contract as an integer.
   */
  public int promptForContractAmountOfDays(Scanner scanner) {
    return promptForIntInput("Enter the number of days for the contract: ", scanner);
  }

  /**
   * Prompts for the number of days to advance.
   *
   * @param scanner The {@link Scanner} object for input.
   * @return The number of days to advance as an integer.
   */
  public int promptForNumberOfDaysToAdvance(Scanner scanner) {
    return promptForIntInput("Enter the number of days to advance: ", scanner);
  }

  /**
   * Prompts the user to select a member property from the available options.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   * @return The selected {@link MemberProperty}.
   */
  public MemberProperty promptForMemberProperty(Scanner scanner) {
    String choiceUpdateMenu = "1. Update name\n"
        + "2. Update email\n"
        + "3. Update phone number\n"
        + "0. Exit\n";

    int userChoice = promptForIntInput(choiceUpdateMenu, scanner);

    switch (userChoice) {
      case 1:
        return MemberProperty.NAME;
      case 2:
        return MemberProperty.EMAIL;
      case 3:
        return MemberProperty.PHONENUMBER;
      case 0:
        return MemberProperty.EXIT;
      default:
        return MemberProperty.INVALID_CHOICE;
    }
  }

  /**
   * Prompts the user to select an item category from the available options.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   * @return The selected item category as a {@link String}.
   */
  public ItemCategorySelection promptForItemCategorySelection(Scanner scanner) {
    String categoryMenu = "\nEnter the category of the item by writing the number in the list\n"
        + "1: Tool\n"
        + "2: Vehicle\n"
        + "3: Game\n"
        + "4: Toy\n"
        + "5: Sport\n"
        + "6: Other\n"
        + "0: Exit\n";

    int userChoice = promptForIntInput(categoryMenu, scanner);
    switch (userChoice) {
      case 1:
        return ItemCategorySelection.TOOL;
      case 2:
        return ItemCategorySelection.VEHICLE;
      case 3:
        return ItemCategorySelection.GAME;
      case 4:
        return ItemCategorySelection.TOY;
      case 5:
        return ItemCategorySelection.SPORT;
      case 6:
        return ItemCategorySelection.OTHER;
      case 0:
        return ItemCategorySelection.EXIT;
      default:
        return ItemCategorySelection.INVALID_CHOICE;
    }
  }

  /**
   * Displays the current day to the user.
   *
   * @param day The current day to be displayed.
   */
  public void displayCurrentDay(int day) {
    System.out.println("Current day: " + day);
  }

  /**
   * Prompts the user with a question and retrieves a string response.
   *
   * @param question The question to present to the user.
   * @param scanner  The {@link Scanner} object for input.
   * @return A string representing the user's answer.
   */
  private String promptForStringInput(String question, Scanner scanner) {
    System.out.print(question);
    return scanner.nextLine();
  }

  /**
   * Prompts the user with a question and retrieves an integer response.
   *
   * @param question The question to present to the user.
   * @param scanner  The {@link Scanner} object for input.
   * @return An integer representing the user's answer.
   */
  private int promptForIntInput(String question, Scanner scanner) {
    System.out.print(question);
    int input = scanner.nextInt(); 
    scanner.nextLine();
    return input;
  }

  /**
   * Presents the item information to the user.
   *
   * @param allContractDtos The list of all contracts.
   * @param itemDto The item to present.
   */
  public void presentItemInfo(ArrayList<ContractDto> allContractDtos, ItemDto itemDto) {
    System.out.println("Item name: " + itemDto.getName());
    System.out.println("Item category: " + itemDto.getCategory());
    System.out.println("Item description: " + itemDto.getDescription());
    System.out.println("Item cost per day: " + itemDto.getCostPerDay());
    System.out.println("Contracts:");
    System.out.println("____________________________");
    if (allContractDtos.isEmpty()) {
      System.out.println("No contracts for this item.");
    } else {
      presentItemContracts(allContractDtos);
    }
  }

  private void presentItemContracts(ArrayList<ContractDto> contractDtos) {
    for (ContractDto contractDto : contractDtos) {
      System.out.println("    Contract start day: " + contractDto.getStartDay());
      System.out.println("    Contract end day: " + contractDto.getEndDay());
      System.out.println("    Contract borrower name: " + contractDto.getBorrowerName());
      System.out.println("    Contract status: " + contractDto.getStatus());
      System.out.println("____________________________");
    }
  }
}
