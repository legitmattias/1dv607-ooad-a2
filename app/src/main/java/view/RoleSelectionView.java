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
   * Prompts the user to select a role from the provided menu.
   *
   * <p>
   * The method prints out the selection menu and reads user input from the
   * {@link Scanner}. Based on the input,
   * it returns the appropriate {@link UserRole}, or throws an exception if the
   * input is invalid.
   * </p>
   *
   * @param scanner       the {@link Scanner} to capture user input.
   * @param selectionMenu the menu of options displayed to the user.
   * @return the {@link UserRole} selected by the user.
   * @throws IllegalArgumentException if an invalid input is provided.
   */
  public UserRole promptMenuSelection(Scanner scanner, String selectionMenu) {
    System.out.print(selectionMenu);
    int userInput = scanner.nextInt();

    switch (userInput) {
      case 1:
        return UserRole.ADMIN;
      case 2:
        return UserRole.MEMBER;
      case 0:
        return UserRole.EXIT;
      default:
        throw new IllegalArgumentException("Invalid input. No role selected.");
    }
  }
}
