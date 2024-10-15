package model.contract;

// import model.item;
// import model.member;
import model.utils.IdGenerator;

public class ContractFactory {
  private IdGenerator idGenerator;

  public ContractFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  /**
   * Creates and returns an instance of Contract
   *
   * @param id - An unique identifier
   * @param item - The item the contract should involve
   * @param borrower - The member that borrows the item
   * @param lender - The member that lends the item
   * @param startDate - The first day of the contract period
   * @param endDate - The last day the contract is active
   * @param totalCost - Total cost of the rental
   * @return - A Contract instance
   */
  public Contract createContract(
    Item item,
    Member borrower,
    Member lender,
    int startDate,
    int endDate,
    int totalCost
  ) {
    return new Contract(
      this.idGenerator.generateId(),
      item,
      borrower,
      lender,
      startDate,
      endDate,
      totalCost
    );
  }
}
