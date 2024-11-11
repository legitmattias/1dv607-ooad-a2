package controller;

import java.util.InputMismatchException;
import java.util.Scanner;
import view.RoleSelectionView;
import view.UserView;

/**
 * The {@code UserController} class manages the user interface and interactions
 * for both admin and member roles. It handles the selection of user roles,
 * displays the corresponding menus, and delegates the execution of commands
 * based on the user's input.
 */
public class UserController {

  private RoleSelectionView roleSelectionView;
  private SystemController controller;
  private UserView userView;

  /**
   * Constructs a {@code UserController} with the specified views and controller.
   *
   * @param controller        The main {@link Controller} for handling system
   *                          logic.
   * @param userView          The {@link UserView} for displaying user messages.
   * @param roleSelectionView The {@link RoleSelectionView} for selecting user
   *                          roles.
   */
  public UserController(SystemController controller, UserView userView, RoleSelectionView roleSelectionView) {
    this.roleSelectionView = roleSelectionView;
    this.controller = controller;
    this.userView = userView;
  }

  /**
   * Starts the user interface, prompts the user to select a role, and handles
   * the menu based on the selected role.
   *
   * @param scanner  The {@link Scanner} object to capture user input.
   * @param memberId The ID of the member (if applicable).
   */
  public void start(Scanner scanner, String memberId) {
    UserRole userRole = roleSelectionMenu(scanner);
    handleMenu(scanner, userRole, memberId);
  }

  /**
   * Displays the role selection menu and captures the user's choice.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   * @return The {@link UserRole} selected by the user.
   */
  private UserRole roleSelectionMenu(Scanner scanner) {
    String roleSelection = "\nSelect your role:\n"
        + "1. Admin\n"
        + "2. Member\n"
        + "0. Exit\n"
        + "\nEnter choice: ";

    while (true) {
      try {
        UserRole userSelectedRole = roleSelectionView.promptMenuSelection(scanner, roleSelection);
        return userSelectedRole;
      } catch (InputMismatchException e) {
        scanner.nextLine();
        userView.displayErrorMessage("\nInvalid input. No role selected.");
      } catch (IllegalArgumentException e) {
        scanner.nextLine();
        userView.displayErrorMessage("\n" + e.getMessage());
      }
    }
  }

  /**
   * Displays the appropriate menu based on the selected {@link UserRole} and
   * delegates actions to the controller.
   *
   * @param scanner  The {@link Scanner} object to capture user input.
   * @param userRole The selected {@link UserRole}.
   * @param memberId The ID of the member (for member-specific actions).
   */
  private void handleMenu(Scanner scanner, UserRole userRole, String memberId) {
    switch (userRole) {
      case ADMIN:
        handleAdminMenu(scanner);
        break;
      case MEMBER:
        handleMemberMenu(scanner, memberId);
        break;
      default:
        break;
    }
  }

  /**
   * Displays the admin menu and processes admin-specific actions.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  private void handleAdminMenu(Scanner scanner) {
    String adminSelection = "\nAdmin menu:\n"
        + "1. Advance day\n"
        + "2. Create member\n"
        + "3. Delete member\n"
        + "4. Create item\n"
        + "5. Create contract\n"
        + "6. View full Member information\n"
        + "7. View simple member information\n"
        + "8. View verbose member information\n"
        + "0. Exit\n"
        + "\nEnter choice: ";

    boolean keepRunning = true;

    while (keepRunning) {
      try {
        int userChoice = userView.promptMenuSelection(scanner, adminSelection);

        switch (userChoice) {
          case 1:
            controller.handleAdvanceDay(scanner);
            break;
          case 2:
            controller.handleCreateMember(scanner);
            break;
          case 3:
            controller.handleDeleteMember(scanner);
            break;
          case 4:
            controller.handleCreateItem(scanner);
            break;
          case 5:
            controller.handleCreateContract(scanner);
            break;
          case 6:
            controller.handleFullMemberInfo(scanner);
            break;
          case 7:
            controller.handleSimpleMemberInfo();
            break;
          case 8:
            controller.handleVerboseMemberInfo();
            break;
          case 0:
            keepRunning = false;
            break;
          default:
            break;
        }
      } catch (InputMismatchException e) {
        scanner.nextLine();
        userView.displayErrorMessage("\nInvalid input.");
      }
    }
  }

  /**
   * Displays the member menu and processes member-specific actions.
   *
   * @param scanner  The {@link Scanner} object to capture user input.
   * @param memberId The ID of the member for member-specific actions.
   */
  private void handleMemberMenu(Scanner scanner, String memberId) {
    String memberSelection = "\nMember menu:\n"
        + "1. Delete member\n"
        + "2. Create item\n"
        + "3. Create contract\n"
        + "4. View full Member information\n"
        + "5. View simple member information\n"
        + "6. View verbose member information\n"
        + "0. Exit\n"
        + "\nEnter choice: ";

    boolean keepRunning = true;

    while (keepRunning) {
      try {
        int userChoice = userView.promptMenuSelection(scanner, memberSelection);

        switch (userChoice) {
          case 1:
            controller.handleDeleteMember(memberId, scanner);
            return;
          case 2:
            controller.handleCreateItem(memberId, scanner);
            break;
          case 3:
            controller.handleCreateContract(memberId, scanner);
            break;
          case 4:
            controller.handleFullMemberInfo(scanner);
            break;
          case 5:
            controller.handleSimpleMemberInfo();
            break;
          case 6:
            controller.handleVerboseMemberInfo();
            break;
          case 0:
            keepRunning = false;
            break;
          default:
            break;
        }
      } catch (InputMismatchException e) {
        scanner.nextLine();
        userView.displayErrorMessage("\nInvalid input.");
      }
    }
  }
}
