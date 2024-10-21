package model.contract;

import model.item.Item;
import model.member.Member;
import model.utils.IdGenerator;

public class ContractFactory {
  private IdGenerator idGenerator;

  public ContractFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  /**
   * Creates and returns an instance of Contract
   *
   * @param id -      An unique identifier
   * @param item      - The item the contract should involve
   * @param borrower  - The member that borrows the item
   * @param lender    - The member that lends the item
   * @param startDay  - The first day of the contract period
   * @param endDay    - The last day the contract is active
   * @param totalCost - Total cost of the rental
   * @return - A Contract instance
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
