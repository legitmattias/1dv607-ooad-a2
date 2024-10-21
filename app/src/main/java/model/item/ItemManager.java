package model.item;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

import model.member.Member;
import model.time.TimeObserver;
import model.utils.IdGenerator;
import model.database.ItemDataSource;
import model.exceptions.ItemNotFoundException;

/**
 * Manages a collection of {@link Item} objects, providing methods to add,
 * update,
 * retrieve, and delete items. This class acts as a controller for item-related
 * operations, ensuring that items are correctly managed and associated with
 * their
 * owners.
 *
 * <p>
 * The {@link ItemManager} maintains a list of items and provides functionality
 * to create new items, retrieve existing items by their unique identifiers, and
 * update or remove items as necessary.
 * </p>
 *
 * <p>
 * The current day is maintained to track when items were created and is used
 * when
 * creating new items.
 * </p>
 */
public class ItemManager implements TimeObserver {
  private ArrayList<Item> items = new ArrayList<>();
  private ItemFactory itemFactory;
  private int currentDay;
  private final int ITEM_CREATION_CREDIT_BONUS = 100;

  /**
   * Constructs an {@link ItemManager} instance with the specified current day.
   *
   * @param currentDay the current day to be set for item creation.
   */
  public ItemManager(int currentDay, ItemDataSource database) {
    setCurrentDay(currentDay);
    this.itemFactory = new ItemFactory(new IdGenerator());
    loadData(database);
  }

  private void loadData(ItemDataSource database) {
    items = database.loadItems();
  }

  /**
   * Adds a new item for a member.
   *
   * @param name        the name of the item.
   * @param category    the category of the item.
   * @param description the description of the item.
   * @param costPerDay  the cost per day to borrow the item.
   * @param owner       the owner of the item.
   */
  public Member add(String name, ItemCategory category, String description, int costPerDay, Member owner) {

    Item newItem = itemFactory.createItem(name, category, description, getCurrentDay(), costPerDay, owner);

    items.add(newItem);
    rewardMemberForNewItem(owner);
    return owner;
  }

  /**
   * Updates an existing item.
   *
   * @param updatedItem the {@link Item} object containing updated item details.
   * @throws ItemNotFoundException if the item is not found in the system.
   */
  public void update(Item updatedItem) {

    findItem(updatedItem).ifPresentOrElse(
        itemToUpdate -> updateItemFields(itemToUpdate, updatedItem),
        () -> {
          throw new ItemNotFoundException("Item with ID " + updatedItem.getId() + " was not found");
        });
  }

  /**
   * Updates an existing {@link Item} with new attributes.
   * 
   * <p>
   * This method updates the given {@link Item} object with the provided
   * attributes (name, category, description, and costPerDay). If a field is not
   * provided or is left blank (name, description), it retains the original
   * value.
   * </p>
   * 
   * @param item        The {@link Item} object to update.
   * @param name        The new name for the item. If null or blank, the name is
   *                    not updated.
   * @param category    The new {@link ItemCategory} for the item. If null, the
   *                    category is not updated.
   * @param description The new description for the item. If null or blank, the
   *                    description is not updated.
   * @param costPerDay  The new cost per day for borrowing the item. If null, the
   *                    costPerDay is not updated.
   */
  public void update(Item item, String name, ItemCategory category, String description, Integer costPerDay) {
    if (name != null && !name.isBlank()) {
      item.setName(name);
    }
    if (category != null) {
      item.setCategory(category);
    }
    if (description != null && !description.isBlank()) {
      item.setDescription(description);
    }
    if (costPerDay != null) {
      item.setCostPerDay(costPerDay);
    }

    update(item);
  }

  /**
   * Retrieves an item by its unique identifier.
   *
   * @param id the unique identifier of the item.
   * @return an {@link Optional} containing a deep copy of the item if found,
   *         or an empty {@link Optional} if no item with the given ID exists.
   */
  public Optional<Item> getItemById(String id) {
    return items.stream()
        .filter(item -> id.equals(item.getId()))
        .findFirst()
        .map(item -> new Item(item));
  }

  /**
   * Retrieves all items owned by a member.
   *
   * @param member the owner of the items.
   * @return a list of items owned by the member.
   */
  public ArrayList<Item> getItemsOfMember(Member member) {
    return items.stream()
        .filter(item -> item.getOwner().equals(member))
        .collect(Collectors.toCollection(ArrayList::new));
  }

  /**
   * Retrieves all items.
   *
   * @return a copy of the list of all items.
   */
  public ArrayList<Item> getItems() {
    return new ArrayList<>(items);
  }

  /**
   * Deletes an item from the list.
   *
   * @param item the item to delete.
   */
  public void delete(Item item) {
    items.remove(item);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void onDayAdvance(int currentDay) {
    this.currentDay = currentDay;
  }

  private void updateItemFields(Item existingItem, Item newItemData) {
    existingItem.setName(newItemData.getName());
    existingItem.setCategory(newItemData.getCategory());
    existingItem.setDescription(newItemData.getDescription());
    existingItem.setCostPerDay(newItemData.getCostPerDay());
  }

  private Optional<Item> findItem(Item updatedItem) {
    return getItemById(updatedItem.getId());
  }

  private void rewardMemberForNewItem(Member owner) {
    owner.setCredits(owner.getCredits() + ITEM_CREATION_CREDIT_BONUS);
  }

  private int getCurrentDay() {
    return currentDay;
  }

  private void setCurrentDay(int currentDay) {
    if (currentDay < 0) {
      throw new IllegalArgumentException("Current day cannot be negative.");
    }

    this.currentDay = currentDay;
  }
}
