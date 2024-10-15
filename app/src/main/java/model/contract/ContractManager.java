package model.contract;

import java.util.ArrayList;
import java.util.Optional;
import model.time;

public class ContractManager implements TimeObserver {
  private ArrayList<Contract> contracts;
  private ContractFactory contractFactory;
  private int currentDay;

  ContractManager () {
    this.contracts = new ArrayList<Contract>();
    this.contractFactory = new ContractFactory();
  }

  //TODO:

  // Should pass ID to Contract constructor
  public void addContract(
    Item item,
    Member borrower,
    Member lender,
    int startDate,
    int endDate,
    int totalCost
  ) {
    
  }

  public void updateContract(Contract contract) {
  }

  public Optional<Contract> getContractById(String id) {
  } 

  public Optional<Contract> getActiveContractOfItem(Item item) {
  }

  public ArrayList<Contract> getArchivedContractsOfItem(Item item) {
  }

  public ArrayList<Contract> getFutureContractsOfItem(Item item) {
  }
}
