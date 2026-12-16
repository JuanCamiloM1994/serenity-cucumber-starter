Feature: Add transaction

  Scenario: Add new transaction
    Given Juan is logged into the application
    |user|pass|
    When Juan enters the required information for the new transaction
    |12-12-2025|12|Test|
    Then Juan should see a new transaction in the transaction list with the correct details
