package model.item;

import model.utils.IdGenerator;

public class ItemFactory {
  private IdGenerator idGenerator;

  public ItemFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  public Item createItem(String name, ItemCategory category, String description, Member owner, int creationDay) {
      String id = idGenerator.generateId();
      return new Item(id, name, category, description, creationDay, owner);
  }
}
