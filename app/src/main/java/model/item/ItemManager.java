package model.item;

import java.util.ArrayList;
import java.util.Optional;

import model.member.Member;
import model.utils.IdGenerator;

public class ItemManager {
  private ArrayList<Item> items;
  private ItemFactory itemFactory;
  private IdGenerator idGenerator;
  private int currentDay;

  public ItemManager(int currentDay) {
    this.itemFactory = new ItemFactory(new IdGenerator());
  }

  private int getCurrentDay() {
    return currentDay;
  }

  private void setCurrentDay(int currentDay) {
    this.currentDay = currentDay;
  }

  public void addItem(String name, ItemCategory category, String description, Member owner, int creationDay) {
    // Method implementation
  }

  public void updateItem(Item updatedItem) {
    // Method implementation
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

  public ArrayList<Item> getItemsOfMember(Member member) {
    // Method implementation
    return new ArrayList<>();
  }

  public void deleteItem(Item item) {
    // Method implementation
  }
}
