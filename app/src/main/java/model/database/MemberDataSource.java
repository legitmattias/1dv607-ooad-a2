package model.database;

import java.util.ArrayList;
import model.member.Member;

/**
 * The {@link MemberDataSource} interface defines the contract for loading
 * member data from a data source.
 *
 * <p>
 * Classes implementing this interface are responsible for providing access to
 * stored {@link Member} objects,
 * typically retrieved from a database, file, or mock storage. This enables the
 * system to load members
 * as needed for processing.
 * </p>
 */
public interface MemberDataSource {

  /**
   * Loads the list of members from the data source.
   *
   * <p>
   * This method should be implemented to retrieve and return a list of
   * {@link Member} objects
   * from the designated data source, such as a database or mock data structure.
   * </p>
   *
   * @return an {@link ArrayList} of {@link Member} objects representing the
   *         loaded members.
   */
  public ArrayList<Member> loadMembers();
}
