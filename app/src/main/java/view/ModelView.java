package view;

import java.util.ArrayList;
import java.util.Scanner;
import model.dto.ContractDTO;
import model.dto.ItemDTO;
import model.dto.MemberDTO;
import model.dto.SimpleInfoDTO;
import model.dto.VerboseInfoDTO;

/**
 * Represents a ModelView.
 */
public class ModelView {

  /**
   * Prints out a question to the user and returns the answer as a string.
   *
   * @param question A string containing a question to the user.
   * @return A string containing the answer from the user.
   */
  public String promptForInfo(String question, Scanner scanner) {
    String answer;
    System.out.println(question);
    answer = scanner.nextLine();

    return answer;
  }

  /**
   * Presents the properties of a MemberDTO object to the user.
   *
   * @param info The MemberDTO Info object.
   */
  public void presentFullMemberInfo(MemberDTO info) {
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
   * @param simpleInfoList An array of SimpleInfoDTO.
   */
  public void presentSimpleMemberInfo(ArrayList<SimpleInfoDTO> simpleInfoList) {
    int counter = 1;
    for (SimpleInfoDTO info : simpleInfoList) {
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
   * @param verboseInfoList The list of VerboseInfoDTOs.
   */
  public void presentVerboseMemberInfo(ArrayList<VerboseInfoDTO> verboseInfoList) {
    int counter = 1;
    for (VerboseInfoDTO info : verboseInfoList) {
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
 * Displays detailed information for each item in the provided list of {@link ItemDTO} objects.
 * 
 * <p>This method iterates through the list of items and prints the name, category,
 * and description of each item. It also displays information about the item's
 * current active contract, including the borrower's name, start day, and end day.</p>
 * 
 * @param items the list of {@link ItemDTO} objects to be displayed in verbose format.
 */
  private void listItemsInVerbose(ArrayList<ItemDTO> items) {
    for (ItemDTO item : items) {
      System.out.println("    Item name: " + item.getName());
      System.out.println("    Item category: " + item.getCategory());
      System.out.println("    Description: " + item.getDescription());

      ContractDTO contract = item.getActiveContract();
      System.out.println("    Current contract:");
      System.out.println("        Borrower name: " + contract.getBorrowerName());
      System.out.println("        Start day: " + contract.getStartDay());
      System.out.println("        End day: " + contract.getEndDay());
    }
  }

  /**
   * Prints out all members and returns an index.
   *
   * @param members A list of members.
   * @returns An integer representing the chosen member.
   */
  public int promptForMemberSelection(ArrayList<MemberDTO> members, Scanner scanner) {
    int counter = 1;
    for (MemberDTO member : members) {
      System.out.println(counter + ":");
      System.out.println("  Name: " + member.getName());
      System.out.println("  Email: " + member.getEmail());
      System.out.println("____________________________");
    }

    System.out.println("\n Press 0 to cancel.");

    return scanner.nextInt();
  }

  /**
   * Returns an integer representing the chosen item index.
   * List starts counting at 1.
   *
   * @param items   An ArrayList of ItemDTO's
   * @param scanner A scanner used for input.
   * @return
   */
  public int promptForItemSelection(ArrayList<ItemDTO> items, Scanner scanner) {
    int counter = 1;
    for (ItemDTO item : items) {
      System.out.println(counter + ":");
      System.out.println("  Name: " + item.getName());
      System.out.println("  Category: " + item.getCategory());
      System.out.println("____________________________");
    }

    System.out.println("\n Press 0 to cancel.");

    return scanner.nextInt();
  }

  /**
   * Asks the user if they are sure to delete the member, yes or no.
   * 
   * @return True if deletion is confirmed.
   */
  public boolean confirmMemberDeletion(Scanner scanner) {
    System.out.println("Are you sure you want to delete current member?");
    System.out.println("1. Yes");
    System.out.println("2. No, cancel deletion.");
    int input = scanner.nextInt();
    return input == 1;
  }

  /**
   * Prompts the user with a question about what member that should be deleted.
   *
   * @param members - The list of MemberDTOs.
   * @return An integer representing the index of the member to be deleted.
   */
  public int promptForMemberDeletion(ArrayList<MemberDTO> members, Scanner scanner) {
    System.out.println("What member would you like to delete?");
    int counter = 1;

    for (MemberDTO member : members) {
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
   * @param items A list of ItemDTO's
   * @return An integer representing the index of the item to borrow.
   */
  public int promptForItemToBorrow(ArrayList<ItemDTO> items, Scanner scanner) {
    System.out.println("What item would you like to borrow?");
    int counter = 1;
    for (ItemDTO item : items) {
      System.out.println(counter + ": ");
      System.out.println("    Name: " + item.getName());
      System.out.println("    Description: " + item.getDescription());
      System.out.println("    Cost per day: " + item.getCostPerDay());
      System.out.println("____________________________");
      counter++;
    }

    System.out.println("\n Press 0 to cancel.");

    return scanner.nextInt();
  }

  /**
   * Displays a message to the user.
   *
   * @param message The message to display.
   */
  public void displayMessage(String message) {
    System.out.println(message);
  }

  /**
   * Displays an error message to the user.
   *
   * @param message The message to be displayed.
   */
  public void displayErrorMessage(String message) {
    System.out.println(message);
  }
}
