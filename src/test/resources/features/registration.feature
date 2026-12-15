Feature: Registration

  Scenario: Successful registration
    Given Juan wants to sign up in the application
    When Juan sends the required information to sign up
    Then Juan should have a new account created



  Scenario: Missing required fields for registration
    Given Juan wants to sign up in the application
    When Juan does not send the required information
    Then Juan should be told all fields are required