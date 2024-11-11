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
    while (true) {
      try {
        UserRole userSelectedRole = roleSelectionView.promptRoleSelectionMenu(scanner);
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
    boolean keepRunning = true;

    while (keepRunning) {
      switch (userRole) {
        case ADMIN:
          handleAdminMenu(scanner);
          break;
        case MEMBER:
          handleMemberMenu(scanner, memberId);
          break;
        case EXIT:
          keepRunning = false;
          break;
        default:
          break;
      }
    }
  }

  /**
   * Displays the admin menu and processes admin-specific actions.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  private void handleAdminMenu(Scanner scanner) {
    boolean keepRunning = true;

    while (keepRunning) {
      try {
        UserChoice userChoice = userView.promptAdminMenu(scanner);

        switch (userChoice) {
          case ADVANCE_DAY:
            controller.handleAdvanceDay(scanner);
            break;
          case CREATE_MEMBER:
            controller.handleCreateMember(scanner);
            break;
          case DELETE_MEMBER:
            controller.handleDeleteMember(scanner);
            break;
          case CREATE_ITEM:
            controller.handleCreateItem(scanner);
            break;
          case CREATE_CONTRACT:
            controller.handleCreateContract(scanner);
            break;
          case VIEW_FULL_MEMBER_INFO:
            controller.handleFullMemberInfo(scanner);
            break;
          case VIEW_SIMPLE_MEMBER_INFO:
            controller.handleSimpleMemberInfo();
            break;
          case VIEW_VERBOSE_MEMBER_INFO:
            controller.handleVerboseMemberInfo();
            break;
          case EXIT:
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
    boolean keepRunning = true;

    while (keepRunning) {
      try {
        UserChoice userChoice = userView.promptMemberChoice(scanner);

        switch (userChoice) {
          case DELETE_MEMBER:
            controller.handleDeleteMember(memberId, scanner);
            return;
          case CREATE_ITEM:
            controller.handleCreateItem(memberId, scanner);
            break;
          case CREATE_CONTRACT:
            controller.handleCreateContract(memberId, scanner);
            break;
          case VIEW_FULL_MEMBER_INFO:
            controller.handleFullMemberInfo(scanner);
            break;
          case VIEW_SIMPLE_MEMBER_INFO:
            controller.handleSimpleMemberInfo();
            break;
          case VIEW_VERBOSE_MEMBER_INFO:
            controller.handleVerboseMemberInfo();
            break;
          case EXIT:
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
