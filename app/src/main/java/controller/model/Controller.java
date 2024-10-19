package controller.model;

import model.contract.ContractManager;
import model.item.ItemManager;
import model.member.MemberManager;
import model.time.Time;

public class Controller {
  Time time;
  ContractManager contractManager;
  ItemManager itemManager;
  MemberManager memberManager;
  MockDatabase database;
  ModelView modelView;

  public Controller () {
    time = new Time();
    database = new MockDatabase();
    contractManager = new ContractManager(database, time.getDay());
    itemManager = new ItemManager(database, time.getDay());
    memberManager = new MemberManager(database, time.getDay());
  }

  public void initialize () {}

  public void handleCreateMember () {}

  public void handleCreateItem () {}

  public void handleCreateContract () {}

  public void handleFullMemberInfo () {}

  public void handleSimpleMemberInfo () {}

  public void handleVerboseMemberInfo () {}

  public void handleAdvanceDay () {}

  public void handleDeleteMember () {}

  private void createItem () {}

  private void createContract () {}

  private void createMember () {}

  private void getFullMemberInfo () {}

  private void getSimpleMemberInfo () {}

  private void getVerboseMemberInfo () {}

  private void listMembers () {}

  private void listItems () {}
}
