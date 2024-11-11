package controller;

/**
 * Enum representing the different user roles in the system.
 * 
 * <p>
 * The user can take on one of the following roles:
 * <ul>
 * <li>{@link #ADMIN} - Represents an administrative user with access to
 * additional system functionality.
 * <li>{@link #MEMBER} - Represents a regular user with access to standard
 * functionality.
 * <li>{@link #EXIT} - Represents a user action to exit the system.
 * </ul>
 * </p>
 */
public enum UserRole {
  ADMIN,
  MEMBER,
  EXIT,
  INVALID_ROLE
}
