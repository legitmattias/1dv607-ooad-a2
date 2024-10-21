package model.dto;

/**
 * A Data Transfer Object (DTO) representing the contract details.
 * This object is used to transfer contract data between the Model and View
 * layers.
 */
public class ContractDto {
  private String borrowerName;
  private int startDay;
  private int endDay;

  /**
   * Constructs a new {@link ContractDto} with the given details.
   *
   * @param borrowerName The name of the member borrowing the item.
   * @param startDay     The day the contract started.
   * @param endDay       The day the contract ends.
   */
  public ContractDto(String borrowerName, int startDay, int endDay) {
    this.borrowerName = borrowerName;
    this.startDay = startDay;
    this.endDay = endDay;
  }

  /**
   * Gets the name of the borrower.
   *
   * @return the name of the borrower.
   */
  public String getBorrowerName() {
    return borrowerName;
  }

  /**
   * Gets the contract's start day.
   *
   * @return the contract's start day as an integer.
   */
  public int getStartDay() {
    return startDay;
  }

  /**
   * Gets the contract's end day.
   *
   * @return the contract's end day as an integer.
   */
  public int getEndDay() {
    return endDay;
  }

  /**
   * {@inheritDoc}
   * <p>
   * This method returns a string representation of the summarized
   * contract info for debugging purposes.
   * </p>
   */
  @Override
  public String toString() {
    return "ContractDto{"
        + "borrowerName='" + borrowerName + '\'' +
        ", startDay=" + startDay
        + ", endDay=" + endDay
        + '}';
  }
}
