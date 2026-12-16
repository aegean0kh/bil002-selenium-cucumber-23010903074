Feature: SauceDemo Login
  As a user I want to log in to SauceDemo

  Scenario: Successful login with valid credentials
    Given user is on the login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should see the products page

  Scenario: Failed login with locked out user
    Given user is on the login page
    When user logs in with username "locked_out_user" and password "secret_sauce"
    Then an error message should be displayed
