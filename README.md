# Assignment 2: The Stuff Lending System

**Date**: 2024-11-17  
**Performed by**: Mattias Ubbesen (mu222cu), Alex Lindström (al223gv), Alex Söderberg (as228gc)

---

## Overview

This document provides an overview of our implementation for Assignment 2: The Stuff Lending System. The aim of this assignment was to develop a system for managing lending items between members, utilizing object-oriented principles, design patterns, and clear separation of concerns.

In addition to this document, we have included the following attachments:
- **`design.md`**: Contains all design diagrams (class, sequence, and object diagrams).
- **`testreport.md`**: Includes a comprehensive test report with all test cases and their results.

---

## Implementation Details

### **Architecture**

The system is structured into several layers to ensure modularity and maintainability:
1. **Controller Layer**: Responsible for handling user actions and coordinating between the view and model layers. Controllers manage system logic while delegating specific tasks to the model and view layers.
2. **Model Layer**: Implements the core business logic and manages the system's data (e.g., members, items, contracts). It ensures data integrity and enforces business rules.
3. **View Layer**: Handles all user interactions, including displaying menus, prompts, and feedback.

### **Core Features**

#### Member Management
- Add, update, and delete members.
- Retrieve information about members, including:
  - **Simple Info**: Displays basic details.
  - **Verbose Info**: Includes detailed information about items owned and contracts.
  - **Full Info**: Displays personal data for a member.

#### Item Management
- Create and manage items with the following attributes:
  - Name, description, category, cost per day, and ownership.
- Items are linked to their owners, and new item creation rewards the owner with additional credits.

#### Contract Management
- Create, view, and manage lending contracts.
- Contracts include:
  - Borrower and lender information.
  - Start and end dates.
  - Item details and total cost.
- Credits are deducted from the borrower and added to the lender when a contract is created.

#### Time Management
- Supports advancing the system's day by a specified number of days.
- Automatically updates the status of contracts (active, future, or archived) based on the current day.

---

## Additional Implementation Details

1. **Defensive Handling in Managers**:
   - The `MemberManager`, `ItemManager`, and `ContractManager` always return copies of `Member`, `Item`, and `Contract` objects. This ensures that the controller layer does not manipulate the actual objects directly. Instead, after the controller applies any changes to the copies, the updated data is passed back to the managers, which then update the actual objects. This design enhances the integrity of the model.

2. **Use of DTOs**:
   - The controller layer uses Data Transfer Objects (DTOs) to pass data about members, items, and contracts to the view layer. This abstraction separates the internal implementation of objects from the data presented to the user.

3. **Interfaces**:
   - Multiple interfaces are used where appropriate to define contracts and promote flexibility in the system's architecture.

---

## Improvements from Feedback

Based on the feedback received, we implemented the following changes:
1. **Moved Menu Strings to View**:
   - All strings related to menu options and prompts are now encapsulated in the view layer, ensuring a clean separation of concerns.
2. **Replaced Magic Numbers with Enums**:
   - Enums are used for menu options and other categorical data to enhance readability and reduce errors.
3. **Fixed Time Passing Issues**:
   - Resolved a bug where the `advance day` feature was not working correctly.
4. **Resolved Checkstyle and FindBugs Issues**:
   - Refactored code to address all reported issues, including defensive copying and avoiding mutable objects being passed to the controller.
