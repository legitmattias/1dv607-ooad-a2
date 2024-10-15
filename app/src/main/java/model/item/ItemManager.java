package model.item;

import java.util.ArrayList;
import java.util.Optional;


import model.utils.IdGenerator;

public class ItemManager {
    private ArrayList<Item> items;
    private ItemFactory itemFactory;
    private IdGenerator idGenerator;
    private int currentDay;

    public ItemManager() {
        this.itemFactory = new ItemFactory(new IdGenerator());
    }

    public void addItem(String name, ItemCategory category, String description, Member owner, int creationDay) {
        // Method implementation
    }

    public void updateItem(Item updatedItem) {
        // Method implementation
    }

    public Optional<Item> getItemById(String id) {
        // Method implementation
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
 