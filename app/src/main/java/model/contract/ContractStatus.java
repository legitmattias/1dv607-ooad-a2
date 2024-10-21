package model.contract;

/**
 * The {@link ContractStatus} enum represents the various statuses that a contract can have in the system.
 *
 * <p>Contracts can have one of the following statuses:</p>
 * <ul>
 *   <li>{@link #ARCHIVED} - The contract has been completed and is no longer active.</li>
 *   <li>{@link #ACTIVE} - The contract is currently in effect and ongoing.</li>
 *   <li>{@link #FUTURE} - The contract is scheduled to start at a future date.</li>
 * </ul>
 */
public enum ContractStatus {
  
  /** The contract has been completed and is no longer active. */
  ARCHIVED,

  /** The contract is currently in effect and ongoing. */
  ACTIVE,

  /** The contract is scheduled to start at a future date. */
  FUTURE
}
