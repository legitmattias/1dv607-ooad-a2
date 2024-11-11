package view;

import controller.UserRole;
import java.util.Scanner;

/**
 * The {@link RoleSelectionView} class handles the user interface for selecting
 * a user role.
 * 
 * <p>
 * This class provides a menu for the user to choose between different user
 * roles, such as {@link UserRole#ADMIN},
 * {@link UserRole#MEMBER}, or to exit the system. It prompts the user for input
 * and returns the corresponding
 * {@link UserRole} based on the user's selection.
 * </p>
 */
public class RoleSelectionView {

  /**
   * Displays the role selection menu and prompts the user to choose a role.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   * @return The selected role as a {@link String}.
   */
  public UserRole promptRoleSelectionMenu(Scanner scanner) {
    String roleSelection = "\nSelect your role:\n"
        + "1. Admin\n"
        + "2. Member\n"
        + "0. Exit\n"
        + "\nEnter choice: ";

    System.out.println(roleSelection);

    int userChoice = scanner.nextInt();

    switch (userChoice) {
      case 1:
        return UserRole.ADMIN;
      case 2:
        return UserRole.MEMBER;
      case 0:
        return UserRole.EXIT;
      default:
        return UserRole.INVALID_ROLE;
    }
  }
}
