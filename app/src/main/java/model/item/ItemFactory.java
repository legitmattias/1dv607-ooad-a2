package model.item;

import model.utils.IdGenerator;
import model.member.Member;

public class ItemFactory {
  private IdGenerator idGenerator;

  public ItemFactory(IdGenerator idGenerator) {
    this.idGenerator = idGenerator;
  }

  public Item createItem(String name, ItemCategory category, String description, int costPerDay, int creationDay, Member owner) {
      String id = idGenerator.generateId();
      return new Item(id, name, category, description, creationDay, costPerDay, owner);
  }
}
