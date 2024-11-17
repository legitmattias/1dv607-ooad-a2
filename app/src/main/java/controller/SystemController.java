package controller;

import java.util.Scanner;
import model.exceptions.MemberNotFoundException;
import model.member.Member;
import model.member.MemberManager;

/**
 * Interface for the system controller.
 */
public interface SystemController {
  /**
   * Handles the request from the suer to advance day.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleAdvanceDay(Scanner scanner);

  /**
   * Handles a request from the user to create a new member.
   *
   * @param scanner Scanner for taking input.
   */
  public void handleCreateMember(Scanner scanner);

  /**
   * Handles the request to delete a member by their ID.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleDeleteMember(Scanner scanner);

  /**
   * Handles the request to delete a member by their ID.
   * 
   * <p>
   * This method attempts to delete a member from the system by first retrieving
   * the member with the provided ID, and then calling
   * {@link MemberManager#delete(Member)}
   * to remove the member. If the member is not found, a
   * {@link MemberNotFoundException}
   * is thrown and handled.
   * </p>
   *
   * @param memberId the ID of the member to be deleted.
   */
  public void handleDeleteMember(String memberId, Scanner scanner);

  /**
   * Handles the request to create new item.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleCreateItem(Scanner scanner);

  /**
   * Handles the request from the user to create a new item.
   *
   * @param memberId The ID of the current member
   * @param scanner  Scanner for taking input
   */
  public void handleCreateItem(String memberId, Scanner scanner);

  /**
   * Handles the creation from a contract, where the borrower is selected by the
   * user.
   *
   * @param scanner the {@link Scanner} to capture user input.
   */
  public void handleCreateContract(Scanner scanner);

  /**
   * Handles the request to create a contract.
   *
   * @param memberId - The borrower's id.
   * @param scanner  - The scanner to use for input.
   */
  public void handleCreateContract(String memberId, Scanner scanner);

  /**
   * Handles the request to retrieve full information about a member by their ID.
   * 
   * <p>
   * This method retrieves a list of all members, prompts the user to select a
   * member,
   * and then presents the full information for the selected member.
   * </p>
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleFullMemberInfo(Scanner scanner);

  /**
   * Handles the request to retrieve and display simple information about all
   * members.
   */
  public void handleSimpleMemberInfo();

  /**
   * Handles the request to retrieve and display verbose information about all
   * members,
   * including owned items and active contracts.
   */
  public void handleVerboseMemberInfo();

  /**
   * Handles the process of updating member information.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleUpdateMember(Scanner scanner);

  /**
   * Handles the process of updating member information for a specific member.
   *
   * @param memberId The ID of the member to update.
   * @param scanner  The {@link Scanner} object to capture user input.
   */
  public void handleUpdateMember(String memberId, Scanner scanner);

  /**
   * Handles the process of updating item information.
   *
   * @param scanner The {@link Scanner} object to capture user input.
   */
  public void handleUpdateItem(Scanner scanner);

  /**
   * Handles the process of updating item information for a specific member.
   *
   * @param memberId The ID of the member whose item is to be updated.
   * @param scanner  The {@link Scanner} object to capture user input.
   */
  public void handleUpdateItem(String memberId, Scanner scanner);

  /**
   * Handles the process of listing all items.
   */
  public void handleListItems(Scanner scanner);
}
