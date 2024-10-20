package model.time;

import java.util.ArrayList;

public class Time {
  private int day;
  private ArrayList<TimeObserver> timeObservers;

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
   */
  public void advanceDay(int increment) {
    day += increment;
    notifyObservers();
  }

  /**
   * Returns the current day
   *
   * @return The current day
   */
  public int getDay() {
    return day;
  }

  /**
   * Adds an observer to the list of observers.
   *
   * @param observer
   */
  public void addObserver(TimeObserver observer) {
    timeObservers.add(observer);
  }

  /**
   * Removes an observer from the list of observers.
   *
   * @param observer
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
