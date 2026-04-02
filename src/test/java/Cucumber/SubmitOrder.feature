Feature: E-Commerce Checkout Flow

  Background:
    Given User landed on login page

  Scenario Outline: Positive flow for submitting the order
    Given User logged in with username <username> and password <password>
    When User added product <productName> to the cart
    And Checkout product <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page

    Examples:
      | username                | password     | productName      |
      | md.faizan9902@gmail.com | Password@123 | ZARA COAT 3      |
