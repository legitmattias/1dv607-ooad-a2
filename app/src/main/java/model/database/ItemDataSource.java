package model.database;

import java.util.ArrayList;

import model.item.Item;

public interface ItemDataSource {
  public ArrayList<Item> loadItems ();
}
