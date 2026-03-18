@tag
Feature: Order Product from Ecommerce website

  Background:
    Given Landed on Ecommerce login page

  @Regression
  Scenario Outline: Submitting the order
    Given Logged in with username <username> and password <password>
    When add product "<productName>" to cart
    And checkout product "<productName>" and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page

    Examples:
      | username              | password       | productName |
      | userunknown@gmail.com | UserUnknown369 | ZARA COAT 3 |
