package model.contract;

// import item
// import member
import model.member;
import model.item;

public class Contract {
  private String id;
  private Item item;
  private Member borrower;
  private Member lender;
  private int startDate;
  private int endDate;
  private int totalCost;
  private ContractStatus status;

  /**
   * Creates an instance of Contract
   *
   * @param id - An unique identifier
   * @param item - The item the contract should involve
   * @param borrower - The member that borrows the item
   * @param lender - The member that lends the item
   * @param startDate - The first day of the contract period
   * @param endDate - The last day the contract is active
   * @param totalCost - Total cost of the rental
   * @param status - Archived, Active, or Future
   */
  Contract (String id, Item item, Member borrower, Member lender, int startDate, int endDate, int totalCost, ContractStatus status) {
    this.id = id;
    this.item = item;
    this.borrower = borrower;
    this.lender = lender;
    this.startDate = startDate;
    this.endDate = endDate;
    this.totalCost = totalCost;
    this.status = status;

    validateBorrowerCredits(totalCost); // Throws error
  }

  /**
   * Creates a copy of another Contract instance
   *
   * @param other - The contract to copy. 
   */
  Contract (Contract other) {
    this.id = other.id;
    this.item = other.item;
    this.borrower = other.borrower;
    this.lender = other.lender;
    this.startDate = other.startDate;
    this.endDate = other.endDate;
    this.totalCost = other.totalCost;
    this.status = other.status;
  }

  // Functional requirement 3.1.2
  /**
   * Validates that borrower has enough credits to borrow item
   *
   * @param credits - The borrower's current credit balance
   * @throws Error - If lender does not ahve enough credits
   */
  private void validateBorrowerCredits(int credits) {
    if (credits < this.totalCost) {
      throw new Error("The lender does not have enough credits.")
    }
  }
}
