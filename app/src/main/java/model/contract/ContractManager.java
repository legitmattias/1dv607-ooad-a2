package model.contract;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;
import model.database.ContractDataSource;
import model.item.Item;
import model.member.Member;
import model.time.TimeObserver;
import model.utils.IdGenerator;

/**
 * Manages the lifecycle of {@link Contract} objects, including creating, updating,
 * and retrieving contracts. The {@link ContractManager} also ensures proper 
 * validation for contract creation and credit transfer between members.
 *
 * <p>This class implements {@link TimeObserver} to monitor changes in time and 
 * update contract statuses accordingly. It ensures that contracts are created 
 * with valid start and end dates and manages the transfer of credits between 
 * borrowers and lenders when a contract is created.</p>
 */
public class ContractManager implements TimeObserver {

  private ArrayList<Contract> contracts;
  private ContractFactory contractFactory;
  private int currentDay;

  /**
   * Constructs a new {@link ContractManager} with the specified current day
   * and contract data source.
   *
   * @param currentDay The current day to be set for contract management.
   * @param database The data source to load existing contracts from.
   */
  public ContractManager(int currentDay, ContractDataSource database) {
    this.contractFactory = new ContractFactory(new IdGenerator());
    setCurrentDay(currentDay);
    loadData(database);
  }

  /**
   * Sets the current day for contract management.
   *
   * @param currentDay The current day value.
   * @throws IllegalArgumentException If the current day is negative.
   */
  private void setCurrentDay(int currentDay) {
    if (currentDay < 0) {
      throw new IllegalArgumentException("Current day cannot be negative.");
    }
    this.currentDay = currentDay;
  }

  /**
   * Loads contracts from the specified data source.
   *
   * @param source The data source from which to load contracts.
   */
  private void loadData(ContractDataSource source) {
    contracts = source.loadContracts();
  }

  /**
   * Creates a new contract, validates the details, and transfers credits 
   * between borrower and lender.
   *
   * @param item     The item covered by the contract.
   * @param borrower The member borrowing the item.
   * @param lender   The member lending the item.
   * @param startDay The contract start day.
   * @param endDay   The contract end day.
   * @return A list containing the updated {@link Member} objects for both lender and borrower.
   * @throws IllegalArgumentException If the contract details are invalid.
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

    ArrayList<Member> updatedMembers = new ArrayList<>();
    updatedMembers.add(lender);
    updatedMembers.add(borrower);
    return updatedMembers;
  }

  /**
   * Calculates the total cost for a contract.
   *
   * @param startDay The contract start day.
   * @param endDay The contract end day.
   * @param costPerDay The cost per day to borrow the item.
   * @return The total cost of the contract.
   */
  private int calculateTotalCost(int startDay, int endDay, int costPerDay) {
    int totalDays = endDay - startDay + 1;
    return totalDays * costPerDay;
  }

  /**
   * Validates that the borrower has enough credits for the contract.
   *
   * @param credits The borrower's available credits.
   * @param totalCost The total cost of the contract.
   * @throws IllegalArgumentException If the borrower has insufficient credits.
   */
  private void validateBorrowerCredits(int credits, int totalCost) {
    if (credits < totalCost) {
      throw new IllegalArgumentException("The borrower does not have enough credits.");
    }
  }

  /**
   * Validates the start and end day arguments for the contract.
   *
   * @param startDay The contract start day.
   * @param endDay The contract end day.
   * @throws IllegalArgumentException If the date arguments are invalid.
   */
  private void validateDayArguments(int startDay, int endDay) {
    if (startDay > endDay) {
      throw new IllegalArgumentException("The start day cannot be after the end day.");
    }
    if (startDay < currentDay || endDay < currentDay) {
      throw new IllegalArgumentException("Start or end day cannot be before the current day.");
    }
  }

  /**
   * Validates that the item is available for the specified time period.
   *
   * @param item The item to check.
   * @param startDay The contract start day.
   * @param endDay The contract end day.
   * @throws IllegalArgumentException If the item is unavailable during the time period.
   */
  private void validateItemAvailability(Item item, int startDay, int endDay) {
    getContractsOfItem(item).forEach(contract -> {
      if (startDay > contract.getStartDay() || startDay < contract.getEndDay()) {
        throw new IllegalArgumentException("The item is occupied during this time period.");
      } else if (endDay > contract.getStartDay() || endDay < contract.getEndDay()) {
        throw new IllegalArgumentException("The item is occupied during this time period.");
      }
    });
  }

  /**
   * Transfers credits between the borrower and lender.
   *
   * @param borrower The borrower transferring credits.
   * @param lender The lender receiving credits.
   * @param totalCost The total amount of credits transferred.
   */
  private void transferCredits(Member borrower, Member lender, int totalCost) {
    int borrowerCurrentCredits = borrower.getCredits();
    int lenderCurrentCredits = lender.getCredits();

    borrower.setCredits(borrowerCurrentCredits - totalCost);
    lender.setCredits(lenderCurrentCredits + totalCost);
  }

  /**
   * Retrieves all contracts associated with a specific item.
   *
   * @param item The item to search for contracts.
   * @return A list of contracts for the specified item.
   */
  private ArrayList<Contract> getContractsOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()))
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Retrieves a contract by its ID.
   *
   * @param id The ID of the contract to retrieve.
   * @return An {@link Optional} containing the contract if found, or empty if not found.
   */
  public Optional<Contract> getContractById(String id) {
    return contracts.stream()
        .filter(contract -> id.equals(contract.getId()))
        .findFirst()
        .map(Contract::new);
  }

  /**
   * Retrieves the active contract for an item.
   *
   * @param item The item to search for active contracts.
   * @return An {@link Optional} containing the active contract if found, or empty if not found.
   */
  public Optional<Contract> getActiveContractOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.ACTIVE)
        .findFirst();
  }

  /**
   * Retrieves archived contracts for an item.
   *
   * @param item The item to search for archived contracts.
   * @return A list of archived contracts for the specified item.
   */
  public ArrayList<Contract> getArchivedContractsOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.ARCHIVED)
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Retrieves future contracts for an item.
   *
   * @param item The item to search for future contracts.
   * @return A list of future contracts for the specified item.
   */
  public ArrayList<Contract> getFutureContractsOfItem(Item item) {
    return contracts.stream()
        .filter(contract -> item.equals(contract.getItem()) && contract.getStatus() == ContractStatus.FUTURE)
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Updates the status of all contracts based on the current day.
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
   * Determines the status of a contract based on the current day.
   *
   * @param startDay The contract start day.
   * @param endDay The contract end day.
   * @return The status of the contract based on the current day.
   */
  private ContractStatus determineContractStatus(int startDay, int endDay) {
    if (this.currentDay < startDay) {
      return ContractStatus.FUTURE;
    } else if (this.currentDay > endDay) {
      return ContractStatus.ARCHIVED;
    } else {
      return ContractStatus.ACTIVE;
    }
  }

  /**
   * Updates contract statuses when the day advances.
   *
   * @param day The current day after advancement.
   */
  @Override
  public void onDayAdvance(int day) {
    setCurrentDay(day);
    updateStatusOfContracts();
  }
}
