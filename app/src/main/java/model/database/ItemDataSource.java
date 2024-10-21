package model.database;

import java.util.ArrayList;
import model.item.Item;

/**
 * The {@link ItemDataSource} interface provides a contract for loading item
 * data from a data source.
 *
 * <p>
 * Classes implementing this interface should provide the functionality to load
 * a list of {@link Item} objects,
 * typically from a database or other data storage mechanism. This allows the
 * system to fetch the list of items
 * when initializing or accessing item-related information.
 * </p>
 */
public interface ItemDataSource {

  /**
   * Loads the list of items from the data source.
   *
   * <p>
   * This method should be implemented to retrieve and return a list of
   * {@link Item} objects
   * from a data source such as a database, file, or mock data storage.
   * </p>
   *
   * @return an {@link ArrayList} of {@link Item} objects representing the loaded
   *         items.
   */
  public ArrayList<Item> loadItems();
}
