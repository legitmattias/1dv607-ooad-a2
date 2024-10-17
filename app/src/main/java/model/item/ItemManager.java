package model.item;

import java.util.ArrayList;
import java.util.Optional;

import model.member.Member;
import model.utils.IdGenerator;

public class ItemManager {
  private ArrayList<Item> items = new ArrayList<>();
  private ItemFactory itemFactory;
  private int currentDay;

  public ItemManager(int currentDay) {
    setCurrentDay(currentDay);
    this.itemFactory = new ItemFactory(new IdGenerator());
  }

  private int getCurrentDay() {
    return currentDay;
  }

  private void setCurrentDay(int currentDay) {
    this.currentDay = currentDay;
  }

  /**
   * Adds a new item for a member.
   *
   * @param name the name of the item.
   * @param category the category of the item.
   * @param description the description of the item.
   * @param costPerDay the cost per day to borrow the item.
   * @param owner the owner of the item.
   */
  public void addItem(String name, ItemCategory category, String description, int costPerDay, Member owner) {

    Item newItem = itemFactory.createItem(name, category, description, getCurrentDay(), costPerDay, owner);

    items.add(newItem);
  }

  /**
   * Updates an existing item.
   *
   * @param updatedItem the {@link Item} object containing updated item details.
   */
  public void updateItem(Item updatedItem) {

    findItem(updatedItem).ifPresentOrElse(
      itemToUpdate -> updateItemFields(itemToUpdate, updatedItem),
      () -> { throw new IllegalArgumentException("Item was not found"); }
    );
  }

  // Method to find an item by id
  public Optional<Item> getItemById(String id) {
    for (Item item : items) {
      // If the item's id matches the given id, return it wrapped in Optional
      // (.isPresent() = true).
      if (item.getId().equals(id)) {
        return Optional.of(item);
      }
    }
    // If no match, Optional is empty (.isPresent() = false).
    return Optional.empty();
  }

  /**
   * Retrieves all items owned by a member.
   *
   * @param member the owner of the items.
   * @return a list of items owned by the member.
   */
  public ArrayList<Item> getItemsOfMember(Member member) {
    ArrayList<Item> memberItems = new ArrayList<>();
    for (Item item : items) {
      if (item.getOwner().equals(member)) {
        memberItems.add(item);
      }
    }
    return memberItems;
  }

  /**
   * Deletes an item from the list.
   *
   * @param item the item to delete.
   */
  public void deleteItem(Item item) {
    items.remove(item);
  }

  /**
   * Updates the fields of an item.
   *
   * @param existingItem the item to update.
   * @param newItemData the updated item data.
   */
  private void updateItemFields(Item existingItem, Item newItemData) {
    existingItem.setName(newItemData.getName());
    existingItem.setCategory(newItemData.getCategory());
    existingItem.setDescription(newItemData.getDescription());
    existingItem.setCostPerDay(newItemData.getCostPerDay());
  }

  /**
   * Helper method to find an item by ID.
   *
   * @param updatedItem the updated item containing the ID.
   * @return the {@link Optional} with the item if found.
   */
  private Optional<Item> findItem(Item updatedItem) {
    return getItemById(updatedItem.getId());
  }
}
