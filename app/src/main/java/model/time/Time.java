package model.time;

import java.util.ArrayList;

public class Time {
  private int day;
  private ArrayList<TimeObserver> timeObservers;

  public Time() {
    day = 0;
    timeObservers = new ArrayList<TimeObserver>();
  }

  public void advanceDay() {
    day++;
    notifyObservers();
  }

  public int getDay() {
    return day;
  }

  public void addObserver(TimeObserver observer) {
    timeObservers.add(observer);
  }

  // Is this correct implementation??
  public void removeObserver(TimeObserver observer) {
    timeObservers.remove(observer);
  }

  private void notifyObservers() {
    for (TimeObserver observer : timeObservers) {
      observer.onDayAdvance(day);
    }
  }
}
