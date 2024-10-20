package views;

import java.util.Scanner;

public class UserView {
  public int promptMenuSelection(Scanner scanner, String selectionMenu) {
    System.out.print(selectionMenu);

    int userChoice = scanner.nextInt();

    return userChoice;
  }

  public void displayErrorMessage(String errorMessage) {
    System.out.println(errorMessage);
  }
}
