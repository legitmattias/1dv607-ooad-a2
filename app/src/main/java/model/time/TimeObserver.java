package model.time;

public interface TimeObserver {
  /**
   * Is invoked on incremention of day
   *
   * @param day - The current day
   */
  void onDayAdvance(int day);
}
