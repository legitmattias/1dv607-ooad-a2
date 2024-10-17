package model.contract;

import model.item.Item;
import model.member.Member;

public class Contract {
  private String id;
  private Item item;
  private Member borrower;
  private Member lender;
  private int startDay;
  private int endDay;
  private int totalCost;
  private ContractStatus status;

  /**
   * Creates an instance of Contract
   *
   * @param id - An unique identifier
   * @param item - The item the contract should involve
   * @param borrower - The member that borrows the item
   * @param lender - The member that lends the item
   * @param startDay - The first day of the contract period
   * @param endDay - The last day the contract is active
   * @param totalCost - Total cost of the rental
   * @param status - Archived, Active, or Future
   * @throws Exception - If the borrower does not have enough credits
   */
  public Contract (String id, Item item, Member borrower, Member lender, int startDay, int endDay, int totalCost, ContractStatus status) {
    this.id = id;
    this.item = item;
    this.borrower = borrower;
    this.lender = lender;
    this.startDay = startDay;
    this.endDay = endDay;
    this.totalCost = totalCost;
    this.status = status;

    validateBorrowerCredits(borrower.getCredits()); // Throws exception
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
    this.startDay = other.getStartDay();
    this.endDay = other.getEndDay();
    this.totalCost = other.getTotalCost();
    this.status = other.getStatus();
  }

  // Functional requirement 3.1.2
  /**
   * Validates that borrower has enough credits to borrow item
   *
   * @param credits - The borrower's current credit balance
   * @throws Exception - If lender does not have enough credits
   */
  private void validateBorrowerCredits(int credits) {
    if (credits < this.totalCost) {
      throw new IllegalArgumentException("The borrower does not have enough credits.");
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
    // TODO
    return this.item;
  }

  public Member getBorrower() {
    // TODO
    return this.borrower;
  }
  
  public Member getLender() {
    // TODO
    return this.lender;
  }

  public int getStartDay() {
    return this.startDay;
  }

  public int getEndDay() {
    return this.endDay;
  }

  public int getTotalCost() {
    return this.totalCost;
  }

  public ContractStatus getStatus() {
    return this.status;
  }

  public void setStatus(ContractStatus newStatus) {
    this.status = newStatus;
  }
}
