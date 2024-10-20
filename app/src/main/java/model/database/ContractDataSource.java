package model.database;

import java.util.ArrayList;

import model.contract.Contract;

public interface ContractDataSource {
  public ArrayList<Contract> loadContracts ();
}
