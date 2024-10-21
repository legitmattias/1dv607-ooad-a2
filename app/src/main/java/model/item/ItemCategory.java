package model.item;

/**
 * Represents the various categories that an {@link Item} can belong to in the
 * system.
 *
 * <p>
 * This enum is used to categorize items into distinct types. Each item created
 * in the
 * system must be assigned to one of these categories. The categories help
 * organize
 * and filter items based on their type, providing a clearer structure for item
 * management.
 * </p>
 *
 * <p>
 * The available categories are:
 * </p>
 * <ul>
 * <li>{@link #TOOL} - Items used as tools, such as hammers, drills, etc.</li>
 * <li>{@link #VEHICLE} - Items categorized as vehicles, including cars, bikes,
 * etc.</li>
 * <li>{@link #GAME} - Items related to games, such as board games, video games,
 * etc.</li>
 * <li>{@link #TOY} - Toys for children or adults, such as action figures or
 * dolls.</li>
 * <li>{@link #SPORT} - Items used for sporting activities, such as balls,
 * rackets, etc.</li>
 * <li>{@link #OTHER} - Items that do not fit into the other predefined
 * categories.</li>
 * </ul>
 */
public enum ItemCategory {
  TOOL,
  VEHICLE,
  GAME,
  TOY,
  SPORT,
  OTHER
}
