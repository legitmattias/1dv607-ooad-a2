package model.contract;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

import model.database.ContractDataSource;
import model.item.Item;
import model.member.Member;
import model.time.TimeObserver;
import model.utils.IdGenerator;

public class ContractManager implements TimeObserver {
  private ArrayList<Contract> contracts;
  private ContractFactory contractFactory;
  private int currentDay;

  public ContractManager(int currentDay, ContractDataSource database) {
    this.contractFactory = new ContractFactory(new IdGenerator());
    setCurrentDay(currentDay);
    loadData(database);
  }

  /**
   * Sets current day to a new value.
   *
   * @param currentDay The new current day value.
   * @throws IllegalArgumentException If the current day is a negative number.
   */
  private void setCurrentDay(int currentDay) {
    if (currentDay < 0) {
      throw new IllegalArgumentException("Current day cannot be negative.");
    }
    this.currentDay = currentDay;
  }

  /**
   * Loads contracts from the data source and adds them to the contracts array.
   *
   * @param source The data source to load contracts from.
   */
  private void loadData(ContractDataSource source) {
    contracts = source.loadContracts();
  }

  /**
   * Creates a contract and adds it to the array of contracts.
   * After adding, return the members with updated credits.
   *
   * @param item     - The item the contract should cover
   * @param borrower - The member that borrows the item
   * @param lender   - The member that lends the item
   * @param startDay - The day which the contract starts being active
   * @param endDay   - The last day the contract is active
   */
  public ArrayList<Member> add(
      Item item,
      Member borrower,
      Member lender,
      int startDay,
      int endDay) {

    int totalCost = calculateTotalCost(startDay, endDay, item.getCostPerDay());

    validateBorrowerCredits(borrower.getCredits(), totalCost);
    validateDayArguments(startDay, endDay);
    validateItemAvailability(item, startDay, endDay);

    contracts.add(contractFactory.createContract(
        item,
        borrower,
        lender,
        startDay,
        endDay,
        totalCost,
        determineContractStatus(startDay, endDay)));

    if (!borrower.equals(lender)) {
      transferCredits(borrower, lender, totalCost);
    }

    ArrayList<Member> updatedMembers = new ArrayList<Member>();
    updatedMembers.add(lender);
    updatedMembers.add(borrower);
    return updatedMembers;
  }

  private int calculateTotalCost(int startDay, int endDay, int costPerDay) {
    int totalDays = endDay - startDay + 1; // Add one to include the first day
    return totalDays * costPerDay;
  }

  /**
   * Validates that the borrower has enough credits to borrow item.
   *
   * @param credits
   * @param totalCost
   * @throws IllegalArgumentException If the borrower does not have enough
   *                                  credits.
   */
  private void validateBorrowerCredits(int credits, int totalCost) {
    if (credits < totalCost) {
      throw new IllegalArgumentException("The borrower does not have enough credits.");
    }
  }

  /**
   * Validates that the end day is the same day or after the start day.
   *
   * @param startDay
   * @param endDay
   * @throws IllegalArgumentException If the entered days interferes with each
   *                                  other.
   */
  private void validateDayArguments(int startDay, int endDay) {
    if (startDay > endDay) {
      throw new IllegalArgumentException("The start day can not be after the end day.");
    }

    if (startDay < currentDay || endDay < currentDay) {
      throw new IllegalArgumentException("Start day or end day can not be before the current day.");
    }
  }

  /**
   * 
   * @param item
   * @param startDay
   * @param endDay
   */
  private void validateItemAvailability(Item item, int startDay, int endDay) {
    // Includes all contracts, even the archived contracts
    getContractsOfItem(item).stream()
        .forEach(contract -> {
          if (startDay > contract.getStartDay() || startDay < contract.getEndDay()) {
            throw new IllegalArgumentException("The item is occupied during this time period.");
          } else if (endDay > contract.getStartDay() || endDay < contract.getEndDay()) {
            throw new IllegalArgumentException("The item is occupied during this time period.");
          }
        });
  }

  /**
   * Transfers the total amount of credits from the borrower to the lender.
   *
   * @param borrower
   * @param lender
   * @param totalCost
   */
  private void transferCredits(Member borrower, Member lender, int totalCost) {
    int borrowerCurrentCredits = borrower.getCredits();
    int lenderCurrentCredits = lender.getCredits();

    borrower.setCredits(borrowerCurrentCredits - totalCost);
    lender.setCredits(lenderCurrentCredits + totalCost);
  }

  /**
   * Returns all contracts of an item.
   *
   * @param item The item involved in the returned contracts
   * @return An ArrayList containing all contracts of the item.
   */
  private ArrayList<Contract> getContractsOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()))
        .collect(Collectors.toCollection(ArrayList::new));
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
        .filter(contract -> item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.ACTIVE)
        .findFirst();
  }

  /**
   * Returns an ArrayList containing the archived contracts
   *
   * @param item
   * @return The archived contracts of the item
   */
  public ArrayList<Contract> getArchivedContractsOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.ARCHIVED)
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Returns an ArrayList containing the future contracts
   *
   * @param item
   * @return The future contracts of the item
   */
  public ArrayList<Contract> getFutureContractsOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.FUTURE)
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Updates the status of all contracts
   */
  private void updateStatusOfContracts() {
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
  public void onDayAdvance(int day) {
    setCurrentDay(day);
    updateStatusOfContracts();
  }
}
