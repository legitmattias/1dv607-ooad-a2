package model.database;

import java.util.ArrayList;

import model.member.Member;
import model.contract.Contract;
import model.item.Items;

public class MockDatabase {
  private ArrayList<Item> items;
  private ArrayList<Member> members;
  private ArrayList<Contract> contract;

  public MockDatabase () {
    items = new ArrayList<items>();
    members = new ArrayList<Member>();
    contract = new ArrayList<Contract>();

    addMockData();
  }

  private void addMockData () {}

  public ArrayList<Item> loadItems () {}
  
  public ArrayList<Member> loadMembers () {}
  
  public ArrayList<Contract> loadContracts () {}
}
