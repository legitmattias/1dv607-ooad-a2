package model.contract;

import model.item;
import model.member;

public class ContractFactory {
  public Contract createContract(
      Item item,
      Member borrower,
      Member lender,
      int startDate,
      int endDate,
      int totalCost
    ) {

    // TODO: Generate contract id to pass to new Contract instance
    // return new Contract(id, item, borrower, lender, startDate, endDate, totalCost)
  }
}
