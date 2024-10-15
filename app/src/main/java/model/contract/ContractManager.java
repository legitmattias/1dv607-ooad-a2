package model.contract;

import java.util.ArrayList;
import java.util.Optional;
// import model.time.TimeObserver;

import model.utils.IdGenerator;

public class ContractManager implements TimeObserver {
  private ArrayList<Contract> contracts;
  private ContractFactory contractFactory;
  private int currentDay;

  public ContractManager () {
    this.contracts = new ArrayList<Contract>();
    this.contractFactory = new ContractFactory(new IdGenerator());
  }

  /**
   * Creates a contract and adds it to the array of contracts
   *
   * @param item - The item the contract should cover
   * @param borrower - The member that borrows the item
   * @param lender - The member that lends the item
   * @param startDate - The day which the contract starts being active
   * @param endDate - The last day the contract is active
   * @param totalCost - The total amount of credits for borrowing the item during the given time period
   */
  public void addContract(
    Item item,
    Member borrower,
    Member lender,
    int startDate,
    int endDate,
    int totalCost
  ) {
    contracts.add(contractFactory.createContract(
      item,
      borrower,
      lender,
      startDate,
      endDate,
      totalCost
    ));
  }

  /**
   * Updates the contract with new data
   *
   * @param contract
   */
  public void updateContract(Contract contract) {
  }

  /**
   * Returns a contract with an id property matching the argument
   *
   * @param id
   * @return The contract with the passed id
   */
  public Optional<Contract> getContractById(String id) {
  } 

  /**
   * Returns the active contract of the item
   *
   * @param item
   * @return The active contract of the item
   */
  public Optional<Contract> getActiveContractOfItem(Item item) {
  }

  /**
   * Returns an ArrayList containing the archived contracts
   *
   * @param item
   * @return The archived contracts of the item
   */
  public ArrayList<Contract> getArchivedContractsOfItem(Item item) {
  }

  /**
   * Returns an ArrayList containing the future contracts
   *
   * @param item
   * @return The future contracts of the item
   */
  public ArrayList<Contract> getFutureContractsOfItem(Item item) {
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onDayAdvance() {
  }
}
