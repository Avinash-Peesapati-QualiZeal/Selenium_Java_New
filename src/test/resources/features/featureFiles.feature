Feature: Contact Management
  This feature allows users to create and manage contacts within the CRM system.

  Background:
    Given the user is logged into the CRM system
    And the user navigates to the contact creation screen

  Scenario: Create a new contact with valid inputs
    When the user enters valid data for userName and Password to do login
    And enters valid data in firstName, lastName, Phone Number, Company, and valid email format
    And clicks the 'Save' button
    Then the system displays appropriate message
    And the new contact is saved in the CRM system