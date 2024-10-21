package model.utils;

import java.util.ArrayList;
import java.util.Random;

/**
 * The IdGenerator class is responsible for generating unique alphanumeric IDs.
 */
public class IdGenerator {
  // A registry to keep track of generated IDs to ensure uniqueness.
  private ArrayList<String> idRegistry = new ArrayList<>();

  // Setting up the Id requirements.
  private String allowedCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
  private int idLength = 6;

  // Use Random for generating random numbers
  private Random random = new Random();

  /**
   * Generates a unique ID by generating random IDs and checking
   * for uniqueness within the current session.
   *
   * @return A unique alphanumeric ID.
   */
  public String generateId() {
    String newId;
    do {
      newId = generateRandomId();
    } while (isIdTaken(newId));

    idRegistry.add(newId);
    return newId;
  }

  /**
   * Generates a random alphanumeric ID based on the allowed characters.
   *
   * @return A randomly generated alphanumeric ID of length idLength.
   */
  protected String generateRandomId() {
    StringBuilder sb = new StringBuilder(idLength);
    for (int i = 0; i < idLength; i++) {
      // Use Random.nextInt with bound to get a random index in the allowedCharacters string
      int index = random.nextInt(allowedCharacters.length());
      sb.append(allowedCharacters.charAt(index));
    }
    return sb.toString();
  }

  /**
   * Checks whether the given ID is already taken or not.
   *
   * @param id The ID to check for uniqueness.
   * @return true if the ID is already taken, false otherwise.
   */
  protected boolean isIdTaken(String id) {
    return idRegistry.contains(id);
  }
}
