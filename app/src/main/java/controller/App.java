package controller;

import model.contract.ContractManager;
import model.database.MockDatabase;
import model.item.ItemManager;
import model.member.MemberManager;
import model.time.Time;
import view.ModelView;
import view.RoleSelectionView;
import view.UserView;

import java.util.Scanner;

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
      Time time = new Time();
      String mockMemberId = "W4FGF7";

      MockDatabase mockDatabase = new MockDatabase();
      ContractManager contractManager = new ContractManager(time.getDay(), mockDatabase);
      ItemManager itemManager = new ItemManager(time.getDay(), mockDatabase);
      MemberManager memberManager = new MemberManager(time.getDay(), mockDatabase);

      UserView userView = new UserView();
      ModelView modelView = new ModelView();
      RoleSelectionView roleSelectionView = new RoleSelectionView();

      Controller controller = new Controller(modelView, contractManager, itemManager, memberManager, time);
      UserController userController = new UserController(controller, userView, roleSelectionView);

      userController.start(scanner, mockMemberId);
    }
  }
}
