package model.contract;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

import model.item.Item;
import model.member.Member;
import model.time.TimeObserver;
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
   * 
   * @param source
   */
  // public void loadData(DataSource source) {
  //   // TODO
  // }

  /**
   * Creates a contract and adds it to the array of contracts
   *
   * @param item - The item the contract should cover
   * @param borrower - The member that borrows the item
   * @param lender - The member that lends the item
   * @param startDay - The day which the contract starts being active
   * @param endDay - The last day the contract is active
   * @param totalCost - The total amount of credits for borrowing the item during the given time period
   */
  public void addContract(
    Item item,
    Member borrower,
    Member lender,
    int startDay,
    int endDay,
    int totalCost
  ) {
    contracts.add(contractFactory.createContract(
      item,
      borrower,
      lender,
      startDay,
      endDay,
      totalCost,
      determineContractStatus(startDay, endDay)
    ));
  }

  /**
   * Returns a contract with an id property matching the argument
   *
   * @param id
   * @return The contract with the passed id
   */
  public Optional<Contract> getContractById(String id) {
    return contracts.stream()
      .filter(contract -> id.equals(contract.getId()))
      .findFirst()
      .map(contract -> new Contract(contract));
  } 

  /**
   * Returns the active contract of the item
   *
   * @param item
   * @return The active contract of the item
   */
  public Optional<Contract> getActiveContractOfItem(Item item) {
    return contracts.stream()
      .filter(contract -> 
        item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.ACTIVE)
      .findFirst();
  }

  /**
   * Returns an ArrayList containing the archived contracts
   *
   * @param item
   * @return The archived contracts of the item
   */
  public ArrayList<Contract> getArchivedContractsOfItem(Item item) {
    // TODO
    return contracts.stream()
      .filter(contract -> 
        item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.ARCHIVED
      )
      .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Returns an ArrayList containing the future contracts
   *
   * @param item
   * @return The future contracts of the item
   */
  public ArrayList<Contract> getFutureContractsOfItem(Item item) {
    // TODO
    return contracts.stream()
      .filter(contract -> 
        item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.FUTURE
      )
      .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Updates the status of all contracts
   */
  private void updateStatusOfContracts() {
    // TODO
    for (Contract contract : contracts) {
      int startDay = contract.getStartDay();
      int endDay = contract.getEndDay();

      ContractStatus newStatus = determineContractStatus(startDay, endDay);

      contract.setStatus(newStatus);
    }
  }

  /**
   * Returns the status of the contract
   *
   * @return The status of the contract
   */
  private ContractStatus determineContractStatus(int startDay, int endDay) {
    // TODO
    ContractStatus currentStatus;
    if (this.currentDay < startDay) {
      currentStatus = ContractStatus.FUTURE;
    } else if (this.currentDay > endDay) {
      currentStatus = ContractStatus.ARCHIVED;
    } else {
      currentStatus = ContractStatus.ACTIVE;
    }

    return currentStatus;
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onDayAdvance(int day) {
    this.currentDay = day;
    updateStatusOfContracts();
  }
}
