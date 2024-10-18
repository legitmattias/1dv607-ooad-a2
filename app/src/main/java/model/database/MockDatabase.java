package model.database;

import java.util.ArrayList;

import model.item.Items;
import model.member.Member;
import model.contract.Contract;

public class MockDatabase implements ItemDataSource, MemberDataSource, ContractDataSource {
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
