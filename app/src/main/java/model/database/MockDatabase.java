package model.database;

import java.util.ArrayList;
import model.contract.Contract;
import model.contract.ContractStatus;
import model.item.Item;
import model.item.ItemCategory;
import model.member.Member;

/**
 * MockDatabase simulates a database by storing {@link Item}, {@link Member},
 * and {@link Contract}
 * objects in memory. It implements the {@link ItemDataSource},
 * {@link MemberDataSource},
 * and {@link ContractDataSource} interfaces, providing methods to load and
 * retrieve these objects.
 * 
 * <p>This class uses mock data for demonstration or testing purposes. Data is
 * manually added using
 * the {@code addMockData} method, which populates the {@code ArrayList} fields
 * for items, members,
 * and contracts. It serves as a placeholder for an actual database connection
 * or storage system.
 */
public class MockDatabase implements ItemDataSource, MemberDataSource, ContractDataSource {
  /**
   * A collection of {@link Item} objects representing the items in the database.
   */
  private ArrayList<Item> items;
  /**
   * A collection of {@link Member} objects representing the members in the
   * database.
   */
  private ArrayList<Member> members;
  /**
   * A collection of {@link Contract} objects representing the contracts in the
   * database.
   */
  private ArrayList<Contract> contracts;

  /**
   * Constructs a new {@code MockDatabase} object, initializing the item, member,
   * and contract lists
   * and populating them with mock data using the {@code addMockData} method.
   */
  public MockDatabase() {
    items = new ArrayList<Item>();
    members = new ArrayList<Member>();
    contracts = new ArrayList<Contract>();

    addMockData();
  }

  /**
   * Loads all {@link Item} objects from the mock database and returns them as an
   * {@link ArrayList}.
   *
   * @return a list of all {@link Item} objects stored in the mock database.
   */
  public ArrayList<Item> loadItems() {
    return new ArrayList<>(items);
  }

  /**
   * Loads all {@link Member} objects from the mock database and returns them as
   * an {@link ArrayList}.
   *
   * @return a list of all {@link Member} objects stored in the mock database.
   */
  public ArrayList<Member> loadMembers() {
    return new ArrayList<>(members);
  }

  /**
   * Loads all {@link Contract} objects from the mock database and returns them as
   * an {@link ArrayList}.
   *
   * @return a list of all {@link Contract} objects stored in the mock database.
   */
  public ArrayList<Contract> loadContracts() {
    return new ArrayList<>(contracts);
  }

  /**
   * Populates the {@code items}, {@code members}, and {@code contracts} lists
   * with mock data.
   * This method simulates adding data to a database, useful for testing or
   * demonstration purposes.
   */
  private void addMockData() {
    Member member1 = new Member("W4FGF7", "Alexander Karlsson", "alexander.karlsson@gmail.com", "0704567184", 0);
    final Member member1Copy = new Member(member1);
    members.add(member1);

    Member member2 = new Member("KFL458", "Sven Svensson", "sven.svensson@gmail.com", "0704442123", 0);
    final Member member2Copy = new Member(member2);
    member2.setCredits(200);
    members.add(member2);

    Member member3 = new Member("ABC548", "Kiki Kickson", "kiki.kickson@gmail.com", "0709452123", 0);
    final Member member3Copy = new Member(member3);
    member3.setCredits(500);
    members.add(member3);

    Item item1 = new Item("ITE001", "Super Mario Bros", ItemCategory.GAME, "Ett klassiskt plattformer spel.", 0, 100,
        member1Copy);
    final Item item1Copy = new Item(item1);
    items.add(item1);

    Item item2 = new Item("ITE002", "Hammare", ItemCategory.TOOL,
        "Ett redskap som man kan slå hårt med. (Undvik fingrar)", 0, 10, member2Copy);
    // Item item2Copy = new Item(item2);
    items.add(item2);

    Item item3 = new Item("ITE003", "Skridskor", ItemCategory.SPORT, "Hårt slipade grillor.", 0, 15,
        member3Copy);
    // final Item item3Copy = new Item(item3);
    items.add(item3);

    Item item4 = new Item("ITE004", "Nallebjörn", ItemCategory.TOY, "Lite sliten men mjuk.", 0, 30,
        member3Copy);
    // final Item item3Copy = new Item(item3);
    items.add(item4);

    Contract contract1 = new Contract("CON001", item1Copy, member1Copy, member2Copy, 0, 1, 100, ContractStatus.ACTIVE);
    contracts.add(contract1);

  }
}
