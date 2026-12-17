Feature: SauceDemo Login
  As a user I want to log in with valid credentials and see clear errors for invalid attempts

  Scenario: Successful login with valid credentials
    Given user is on the login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should see the products page

  Scenario Outline: Failed login with invalid credentials
    Given user is on the login page
    When user logs in with username "<username>" and password "<password>"
    Then an error message containing "<expectedError>" should be displayed

    Examples:
      | username        | password     | expectedError                         |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out. |
      | standard_user   | wrong_pass   | Username and password do not match    |
      |                 | secret_sauce | Username is required                  |
