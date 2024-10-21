package model.contract;

import model.item.Item;
import model.member.Member;
import model.utils.IdGenerator;

/**
 * A factory class responsible for creating instances of {@link Contract}.
 * This class uses an {@link IdGenerator} to assign unique IDs to the 
 * contracts it generates.
 */
public class ContractFactory {
  private IdGenerator idGenerator;

  public ContractFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  /**
   * Creates and returns an instance of Contract.
   *
   * @param item the item the contract should involve.
   * @param borrower the member that borrows the item.
   * @param lender the member that lends the item.
   * @param startDay the first day of the contract period.
   * @param endDay the last day the contract is active.
   * @param totalCost total cost of the rental.
   * @return a Contract instance.
   */
  public Contract createContract(
      Item item,
      Member borrower,
      Member lender,
      int startDay,
      int endDay,
      int totalCost,
      ContractStatus status) {
    return new Contract(
        this.idGenerator.generateId(),
        item,
        borrower,
        lender,
        startDay,
        endDay,
        totalCost,
        status);
  }
}
