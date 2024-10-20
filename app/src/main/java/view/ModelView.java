package view;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a ModelView
 */
public class ModelView {
  private Scanner scanner;

  /**
   * Creates an instance of the ModelView class
   */
  public ModelView() {
    this.scanner = new Scanner(System.in);
  }

  /**
   * Prints out a question to the user and returns the answer as a string.
   *
   * @param question A string containing a question to the user.
   * @return A string containing the answer from the user.
   */
  public String promptForInfo(String question) {
    String answer;
    System.out.println(question);
    answer = scanner.nextLine();

    return answer;
  }

  /**
   * Presents the properties of a MemberDTO object to the user.
   *
   * @param info
   */
  public void presentFullMemberInfo(MemberDTO info) {
    System.out.println(info.getId());
    System.out.println(info.getName());
    System.out.println(info.getEmail());
    System.out.println(info.getPhonenumber());
    System.out.println(info.getCredits());
    System.out.println(info.getCreationDay());
  }

  /**
   * Formats and presents simple member information to the user
   *
   * @param simpleInfoList An array of SimpleInfoDTO
   */
  public void presentSimpleMemberInfo(ArrayList<SimpleInfoDTO> simpleInfoList) {
    int counter = 1;
    for (SimpleInfoDTO info : simpleInfoList) {
      System.out.println(counter);
      System.out.println("    " + info.getName());
      System.out.println("    " + info.getEmail());
      System.out.println("    " + info.getCurrentCredits());
      System.out.println("    " + info.getNumberOfItems());
      System.out.println("____________________________");
      counter++;
    }
  }

  /**
   * Formats and presents verbose member information to the user
   *
   * @param verboseInfoList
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
    }
  }

  private void listItemsInVerbose(ArrayList<ItemDTO> items) {
    for (ItemDTO item : items) {
      System.out.println("    Item name: " + item.getName());
      System.out.println("    Item category: " + item.getCategory());
      System.out.println("    Description: " + item.getDescription());
      // TODO

      System.out.println("      Current contract:");
      System.out.println("        Borrower name: " + item.getActiveContract().getBorrowerName());
      System.out.println("        Start day: " + item.getActiveContract().getStartDay());
    }
  }

  /**
   * Formats and outputs a list of members.
   *
   * @param members A list of members
   */
  public void presentMembers(ArrayList<MemberDTO> members) {

  }

  /**
   * Presents a list of items to the user
   *
   * @param items The items that will be formatted and presented.
   */
  public void presentItems(ArrayList<ItemDTO> items) {

  }

  // TODO
  // Should this return string and controller parses the string to int?
  /**
   * Asks the user if they are sure to delete the member, yes or no.
   * 1 = Delete member
   * 2 = Cancel deletion
   * 
   * @return An int as an answer to the question
   */
  public int confirmMemberDeletion() {
    System.out.println("Are you sure you want to delete current member?");
    System.out.println("1. Yes");
    System.out.println("2. No, cancel deletion.");
    return scanner.nextInt();
  }

  /**
   * Prompts the user with a question about what member that should be deleted.
   *
   * @param members
   * @return An integer representing the index of the member to be deleted.
   */
  public int promptForMemberDeletion(ArrayList<MemberDTO> members) {
    System.out.println("What member would you like to delete?");
    int counter = 1;

    for (MemberDTO member : members) {
      System.out.println(counter);
      System.out.println("    ");
    }
    return scanner.nextInt();
  }

  /**
   * Displays an error message to the user
   *
   * @param message The message to be displayed
   */
  public void displayErrorMessage(String message) {
    System.out.println(message);
  }

  /**
   * Prompts the user with a question of how many days to advance.
   *
   * @return An integer that equals the amount of days to increment with.
   */
  public int promptForAdvanceDay() {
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
  public int promptForItemToBorrow(ArrayList<ItemDTO> items) {
    System.out.println("What item would you like to borrow?");
    int counter = 1;
    for (ItemDTO item : items) {
      System.out.println(counter);
      System.out.println("    " + item.getName());
      System.out.println("    " + item.getDescription());
      System.out.println("    " + item.getCostPerDay());
      System.out.println("____________________________");
      counter++;
    }
    return scanner.nextInt();
  }
}
