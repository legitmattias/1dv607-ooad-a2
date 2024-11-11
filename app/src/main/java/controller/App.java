package controller;

import java.util.Scanner;
import model.database.MockDatabase;
import view.ModelView;
import view.RoleSelectionView;
import view.UserView;

/**
 * Responsible for staring the application.
 */
public class App {
  /**
   * Application starting point.
   *
   * @param args command line arguments.
   */
  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in, "UTF-8")) {
      String mockMemberId = "W4FGF7";

      MockDatabase mockDatabase = new MockDatabase();

      UserView userView = new UserView();
      ModelView modelView = new ModelView();
      RoleSelectionView roleSelectionView = new RoleSelectionView();

      Controller controller = new Controller(modelView, mockDatabase);
      UserController userController = new UserController(controller, userView, roleSelectionView);

      userController.start(scanner, mockMemberId);
    }
  }
}
