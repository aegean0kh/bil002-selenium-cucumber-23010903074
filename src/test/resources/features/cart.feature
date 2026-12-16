Feature: SauceDemo Shopping Cart
  As a logged-in user I want to add items to the cart

  Scenario Outline: Add a single product to the cart
    Given user is logged in as "standard_user" with password "secret_sauce"
    When user adds product "<productId>" to the cart
    Then the cart badge count should be "<expectedCount>"

    Examples:
      | productId                 | expectedCount |
      | sauce-labs-backpack       | 1             |
      | sauce-labs-bike-light     | 1             |