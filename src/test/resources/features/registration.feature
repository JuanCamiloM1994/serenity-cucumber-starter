Feature: Registration

  Scenario: Successful registration
    Given Juan wants to sign up in the application
    When Juan sends the required information to sign up
    Then Juan should have a new account created