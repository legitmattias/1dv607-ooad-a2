package views;

import java.util.Scanner;

import controller.UserRole;

public class RoleSelectionView {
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
