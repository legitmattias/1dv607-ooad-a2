package controller;

/**
 * Represents the various choices a user can make in the system.
 */
public enum UserChoice {
  /**
   * Choice to advance the day.
   */
  ADVANCE_DAY,
  CREATE_MEMBER,
  DELETE_MEMBER,
  CREATE_ITEM,
  CREATE_CONTRACT,
  VIEW_FULL_MEMBER_INFO,
  VIEW_SIMPLE_MEMBER_INFO,
  VIEW_VERBOSE_MEMBER_INFO,
  EXIT,
  INVALID_CHOICE
}
