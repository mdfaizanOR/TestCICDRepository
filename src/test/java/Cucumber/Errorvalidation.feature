@ErrorValidation
Feature: Login Page Error Validation

  Scenario Outline: Error validation for login page

    Given User landed on login page
    When User logged in with username <username> and password <password>
    Then "Incorrect email or password." message is displayed

    Examples:
      | username                | password     |
      | md.faizan9902@gmail.com | password@123 |
