package view;

import java.util.Scanner;

/**
 * Represents the view for user interactions in the system.
 * 
 * <p>This class provides methods to display menus and capture user input, as well
 * as displaying error messages to the user.</p>
 */
public class UserView {

    /**
     * Prompts the user with a selection menu and returns the user's choice.
     * 
     * <p>This method displays the given selection menu and captures the user's
     * input. The user is expected to provide a numeric selection, which is then
     * returned.</p>
     * 
     * @param scanner the {@link Scanner} object used to capture user input.
     * @param selectionMenu the menu or message to display for user selection.
     * @return the numeric choice entered by the user.
     */
    public int promptMenuSelection(Scanner scanner, String selectionMenu) {
        System.out.print(selectionMenu);

        int userChoice = scanner.nextInt();

        return userChoice;
    }

    /**
     * Displays an error message to the user.
     * 
     * <p>This method prints the given error message to the console to notify the
     * user of an issue or invalid input.</p>
     * 
     * @param errorMessage the error message to display.
     */
    public void displayErrorMessage(String errorMessage) {
        System.out.println(errorMessage);
    }
}
