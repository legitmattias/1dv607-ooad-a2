package model.contract;


// import model.member.Member;
// import model.item.Item;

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
   * @throws Error - If the borrower does not have enough credits
   */
  public Contract (String id, Item item, Member borrower, Member lender, int startDate, int endDate, int totalCost, ContractStatus status) {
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
  public Contract (Contract other) {
    this.id = other.getId();
    this.item = other.getItem();
    this.borrower = other.getBorrower();
    this.lender = other.getLender();
    this.startDate = other.getStartDate();
    this.endDate = other.getEndDate();
    this.totalCost = other.getTotalCost();
    this.status = other.getStatus();
  }

  // Functional requirement 3.1.2
  /**
   * Validates that borrower has enough credits to borrow item
   *
   * @param credits - The borrower's current credit balance
   * @throws Error - If lender does not have enough credits
   */
  private void validateBorrowerCredits(int credits) {
    if (credits < this.totalCost) {
      throw new Error("The borrower does not have enough credits.");
    }
  }

  /**
   * Returns the id of the contract.
   * 
   * @return The id property
   */
  public String getId() {
    return this.id;
  }

  public Item getItem() {
    return this.item;
  }

  public Member getBorrower() {
    return borrower;
  }
  
  public Member getLender() {
    return this.lender;
  }

  public int getStartDate() {
    return this.startDate;
  }

  public int getEndDate() {
    return this.endDate;
  }

  public int getTotalCost() {
    return this.totalCost;
  }

  public ContractStatus getStatus() {
    return this.status;
  }
}
