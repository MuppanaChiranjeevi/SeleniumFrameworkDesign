@tag
Feature: Error Validation

  @EValidation
  Scenario Outline: Validate the invalid login
    Given Open login page
    When Attempt login with invalid credentials "<username>" and "<password>"
    Then Verify error message "<errorMessage>" is displayed

    Examples:
      | username              | password     | errorMessage                  |
      | userunknown@gmail.com | UserUnknown  | Incorrect email or password. |
