package model.database;

import java.util.ArrayList;
import model.contract.Contract;

/**
 * The {@link ContractDataSource} interface provides a contract for loading
 * contract data from a data source.
 *
 * <p>
 * Classes implementing this interface should offer the functionality to load a
 * list of {@link Contract} objects,
 * typically from a database, file, or other storage mechanisms. This allows the
 * system to fetch contract-related
 * information as needed.
 * </p>
 */
public interface ContractDataSource {

  /**
   * Loads the list of contracts from the data source.
   *
   * <p>
   * This method should be implemented to retrieve and return a list of
   * {@link Contract} objects
   * from a data source such as a database or mock storage.
   * </p>
   *
   * @return an {@link ArrayList} of {@link Contract} objects representing the
   *         loaded contracts.
   */
  public ArrayList<Contract> loadContracts();
}
