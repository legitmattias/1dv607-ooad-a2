package view;

import controller.UserChoice;
import java.util.Scanner;

/**
 * Represents the view for user interactions in the system.
 * 
 * <p>
 * This class provides methods to display menus and capture user input, as well
 * as displaying error messages to the user.
 * </p>
 */
public class UserView {

  /**
   * Prompts the user to choose an option from the member menu.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   * @return The {@link UserChoice} selected by the user.
   */
  public UserChoice promptMemberChoice(Scanner scanner) {
    displayCurrentUserInfo();

    String memberSelectionMenu = "\nMember menu:\n"
        + "1. Delete member\n"
        + "2. Create item\n"
        + "3. Create contract\n"
        + "4. View full Member information\n"
        + "5. View simple member information\n"
        + "6. View verbose member information\n"
        + "7. Update member information\n"
        + "8. Update item information\n"
        + "9. List all items\n"
        + "0. Back\n"
        + "\nEnter choice: ";

    System.out.print(memberSelectionMenu);

    int memberChoice = scanner.nextInt();

    switch (memberChoice) {
      case 1:
        return UserChoice.DELETE_MEMBER;
      case 2:
        return UserChoice.CREATE_ITEM;
      case 3:
        return UserChoice.CREATE_CONTRACT;
      case 4:
        return UserChoice.VIEW_FULL_MEMBER_INFO;
      case 5:
        return UserChoice.VIEW_SIMPLE_MEMBER_INFO;
      case 6:
        return UserChoice.VIEW_VERBOSE_MEMBER_INFO;
      case 7:
        return UserChoice.UPDATE_MEMBER;
      case 8:
        return UserChoice.UPDATE_ITEM;
      case 9:
        return UserChoice.LIST_ITEMS;
      case 0:
        return UserChoice.EXIT;
      default:
        return UserChoice.INVALID_CHOICE;
    }
  }

  /**
   * Displays the admin menu and prompts the user to choose an option.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   * @return The {@link UserChoice} selected by the user.
   */
  public UserChoice promptAdminMenu(Scanner scanner) {
    String adminSelectionMenu = "\nAdmin menu:\n"
        + "1. Advance day\n"
        + "2. Create member\n"
        + "3. Delete member\n"
        + "4. Create item\n"
        + "5. Create contract\n"
        + "6. View full Member information\n"
        + "7. View simple member information\n"
        + "8. View verbose member information\n"
        + "9. Update member information\n"
        + "10. Update item information\n"
        + "11. List all items\n"
        + "0. Back\n"
        + "\nEnter choice: ";

    System.out.print(adminSelectionMenu);

    int adminChoice = scanner.nextInt();

    switch (adminChoice) {
      case 1:
        return UserChoice.ADVANCE_DAY;
      case 2:
        return UserChoice.CREATE_MEMBER;
      case 3:
        return UserChoice.DELETE_MEMBER;
      case 4:
        return UserChoice.CREATE_ITEM;
      case 5:
        return UserChoice.CREATE_CONTRACT;
      case 6:
        return UserChoice.VIEW_FULL_MEMBER_INFO;
      case 7:
        return UserChoice.VIEW_SIMPLE_MEMBER_INFO;
      case 8:
        return UserChoice.VIEW_VERBOSE_MEMBER_INFO;
      case 9:
        return UserChoice.UPDATE_MEMBER;
      case 10:
        return UserChoice.UPDATE_ITEM;
      case 11:
        return UserChoice.LIST_ITEMS;
      case 0:
        return UserChoice.EXIT;
      default:
        return UserChoice.INVALID_CHOICE;
    }
  }

  /**
   * Displays an error message to the user.
   *
   * <p>
   * This method prints the given error message to the console to notify the
   * user of an issue or invalid input.
   * </p>
   *
   * @param errorMessage the error message to display.
   */
  public void displayErrorMessage(String errorMessage) {
    System.out.println(errorMessage);
  }

  /**
   * Display an error message that input is invalid.
   */
  public void showInvalidInput() {
    System.out.println("Invalid input.");
  }

  private void displayCurrentUserInfo() {
    System.out.println("\n\nCurrent user is a preset member");;
  }
}
