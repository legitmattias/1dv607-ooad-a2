package model.time;

import java.util.ArrayList;
import model.exceptions.InvalidDayException;

/**
 * The {@link Time} class manages the progression of time in the system by
 * keeping track of the current day and notifying all registered 
 * {@link TimeObserver} instances whenever the day advances.
 *
 * <p>
 * This class provides mechanisms to advance the current day and manage a list
 * of observers that are notified whenever the day changes.
 * </p>
 */
public class Time {
  private int day;
  private ArrayList<TimeObserver> timeObservers;

  /**
   * Constructs a new {@link Time} instance with the day initialized to 0 and an
   * empty list of {@link TimeObserver} objects.
   */
  public Time() {
    day = 0;
    timeObservers = new ArrayList<TimeObserver>();
  }

  /**
   * Increments the day with 1.
   */
  public void advanceDay() {
    day++;
    notifyObservers();
  }

  /**
   * Increments a number of days.
   *
   * @param increment Amount of days to increment with.
   * @throws InvalidDayException Thrown if day is not valid.
   */
  public void advanceDay(int increment) {
    day += increment;
    if (day < 0) {
      throw new InvalidDayException("Current day can not be less than 0.");
    }
    notifyObservers();
  }

  /**
   * Returns the current day.
   *
   * @return The current day
   */
  public int getDay() {
    return day;
  }

  /**
   * Adds an observer to the list of observers.
   *
   * @param observer The TimeObserver.
   */
  public void addObserver(TimeObserver observer) {
    timeObservers.add(observer);
  }

  /**
   * Removes an observer from the list of observers.
   *
   * @param observer The TimeObserver.
   */
  public void removeObserver(TimeObserver observer) {
    timeObservers.remove(observer);
  }

  /**
   * Notify the observers with the current day.
   */
  private void notifyObservers() {
    for (TimeObserver observer : timeObservers) {
      observer.onDayAdvance(day);
    }
  }
}
