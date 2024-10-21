package model.time;

/**
 * The {@link TimeObserver} interface defines a method that must be implemented
 * by any class that wishes to observe and respond to changes in the day tracked
 * by the {@link Time} class.
 *
 * <p>
 * Implementing classes will be notified whenever the day advances in the
 * system,
 * allowing them to take actions based on the current day.
 * </p>
 */
public interface TimeObserver {

  /**
   * This method is invoked whenever the day is incremented in the {@link Time}
   * class.
   *
   * <p>
   * Implementing classes should define the behavior that should occur when the
   * day advances.
   * </p>
   *
   * @param day the current day after incrementing.
   */
  void onDayAdvance(int day);
}
