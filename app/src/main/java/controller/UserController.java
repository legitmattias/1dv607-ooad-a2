package controller;

import java.util.InputMismatchException;
import java.util.Scanner;
import views.RoleSelectionView;
import views.UserView;

public class UserController {
  private RoleSelectionView roleSelectionView;
  private Controller controller;
  private UserView userView;

  public UserController() {
    roleSelectionView = new RoleSelectionView();
    controller = new Controller();
    userView = new UserView();
  }

  public void start(Scanner scanner) {
    UserRole userRole = roleSelectionMenu(scanner);

    handleMenu(scanner, userRole);
  }

  private UserRole roleSelectionMenu(Scanner scanner) {
    String roleSelection =
      "\nSelect your role:\n" +
      "1. Admin\n" +
      "2. Member\n" +
      "0. Exit\n" +
      "\nEnter choice: ";

    while (true) {
      try {
        UserRole userSelectedRole = roleSelectionView.promptMenuSelection(scanner, roleSelection);

        return userSelectedRole;
      } catch(InputMismatchException e) {
        scanner.nextLine();
        userView.displayErrorMessage("\nInvalid input. No role selected.");
      } catch(IllegalArgumentException e) {
        scanner.nextLine();
        userView.displayErrorMessage("\n" + e.getMessage());
      }
    }
  }

  private void handleMenu(Scanner scanner, UserRole userRole) {
    switch (userRole) {
      case ADMIN:
        handleAdminMenu(scanner);
        break;
      case MEMBER:
        handleMemberMenu(scanner);
        break;
      default:
        break;
    }
  }

  private void handleAdminMenu(Scanner scanner) {
    String adminSelection =
      "\nAdmin menu:\n" +
      "1. Advance day\n" +
      "2. Create member\n" +
      "3. Delete member\n" +
      "4. Create item\n" +
      "5. Create contract\n" +
      "6. View full Member information\n" +
      "7. View simple member information\n" +
      "8. View verbose member information\n" +
      "0. Exit\n" +
      "\nEnter choice: ";
    
    boolean keepRunning = true;

    while (keepRunning) {
      try {
        int userChoice = userView.promptMenuSelection(scanner, adminSelection);
    
        switch (userChoice) {
          case 1:
            controller.handleAdvanceDay();
            break;
          case 2:
            controller.handleCreateMember();
            break;
          case 3:
            controller.handleDeleteMember();
            break;
          case 4:
            controller.handleCreateItem();
            break;
          case 5:
            controller.handleCreateContract();
            break;
          case 6:
            controller.handleFullMemberInfo();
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
      } catch(InputMismatchException e) {
        scanner.nextLine();

        userView.displayErrorMessage("\nInvalid input.");
      }
    }
  }

  private void handleMemberMenu(Scanner scanner) {
    String memberSelection =
      "\nMember menu:\n" +
      "1. Create member\n" +
      "2. Delete member\n" +
      "3. Create item\n" +
      "4. Create contract\n" +
      "5. View full Member information\n" +
      "6. View simple member information\n" +
      "7. View verbose member information\n" +
      "0. Exit\n" +
      "\nEnter choice: ";

    boolean keepRunning = true;

    while (keepRunning) {
      try {
        int userChoice = userView.promptMenuSelection(scanner, memberSelection);
    
        switch (userChoice) {
          case 1:
            controller.handleCreateMember();
            break;
          case 2:
            controller.handleDeleteMember();
            break;
          case 3:
            controller.handleCreateItem();
            break;
          case 4:
            controller.handleCreateContract();
            break;
          case 5:
            controller.handleFullMemberInfo();
            break;
          case 6:
            controller.handleSimpleMemberInfo();
            break;
          case 7:
            controller.handleVerboseMemberInfo();
            break;
          case 0:
            keepRunning = false;
            break;
          default:
            break;
        }
      } catch(InputMismatchException e) {
        scanner.nextLine();

        userView.displayErrorMessage("\nInvalid input.");
      }
    }
  }
}
