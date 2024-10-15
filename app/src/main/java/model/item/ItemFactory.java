package model.item;

import model.utils.IdGenerator;

public class ItemFactory {

  public ItemFactory() {
  }

  public Item createItem(String name, ItemCategory category, String description, Member owner, int creationDay) {
      IdGenerator idGenerator = new IdGenerator();
      String id = idGenerator.generateId();
      return new Item(id, name, category, description, creationDay, owner);
  }
}
