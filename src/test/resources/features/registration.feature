Feature: Registration

  Scenario Outline: Successful registration
    Given Juan wants to sign up in the application
    When Juan sends the required information to sign up
      | <name> | <last name> | <age> | <email> | <country> |
    Then Juan should have a new account created
    Examples:
      | name  | last name | age | email         | country  |
      | Juan  | Martinez  | 26  | Juan@test.com | Colombia |
      | Pedro | Martinez  | 26  | Juan@test.com | Colombia |


  Scenario: Missing required fields for registration
    Given Juan wants to sign up in the application
    When Juan does not send the required information
    Then Juan should be told all fields are required