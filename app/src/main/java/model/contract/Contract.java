package model.contract;

import model.item.Item;
import model.member.Member;

/**
 * Represents a contract between two members, where one member borrows an item
 * from another for a specified period. A contract includes details about the
 * item being borrowed, the borrower, the lender, the cost of the contract, and
 * the start and end dates of the contract.
 *
 * <p>Each contract has a {@link ContractStatus} to indicate whether it is 
 * active, archived, or set for the future. The contract tracks the start and 
 * end days for the rental period, and handles the financial transaction 
 * between borrower and lender, where credits are transferred based on the 
 * duration and cost of the contract.</p>
 *
 * <p>This class supports cloning to enable copying of contracts when needed. 
 * Contracts are also time-sensitive, and their status is updated when time 
 * advances through the {@link ContractManager}.</p>
 */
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
   * Creates an instance of Contract.
   *
   * @param id        - A unique identifier
   * @param item      - The item the contract should involve
   * @param borrower  - The member that borrows the item
   * @param lender    - The member that lends the item
   * @param startDay  - The first day of the contract period
   * @param endDay    - The last day the contract is active
   * @param totalCost - Total cost of the rental
   * @param status    - Archived, Active, or Future
   * @throws Exception - If the borrower does not have enough credits
   */
  public Contract(String id, Item item, Member borrower, Member lender, int startDay, int endDay, int totalCost,
      ContractStatus status) {
    this.id = id;
    this.item = item;
    this.borrower = borrower;
    this.lender = lender;
    this.startDay = startDay;
    this.endDay = endDay;
    this.totalCost = totalCost;
    this.status = status;
  }

  /**
   * Creates a copy of another Contract instance.
   *
   * @param other - The contract to copy.
   */
  public Contract(Contract other) {
    this.id = other.getId();
    this.item = other.getItem();
    this.borrower = other.getBorrower();
    this.lender = other.getLender();
    this.startDay = other.getStartDay();
    this.endDay = other.getEndDay();
    this.totalCost = other.getTotalCost();
    this.status = other.getStatus();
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
    return this.borrower;
  }

  public Member getLender() {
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
