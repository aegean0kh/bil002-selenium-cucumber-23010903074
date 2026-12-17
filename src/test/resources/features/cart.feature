Feature: SauceDemo Shopping Cart
  As a logged-in user I want to add products to my cart and manage cart items

  Scenario Outline: Add a single product to the cart and verify cart content
    Given user is logged in as "standard_user" with password "secret_sauce"
    When user adds "<productName>" to the cart
    Then the cart badge count should be "<expectedCount>"
    When user opens the shopping cart
    Then the cart should contain "<productName>"

    Examples:
      | productName           | expectedCount |
      | Sauce Labs Backpack   | 1             |
      | Sauce Labs Bike Light | 1             |
      | Sauce Labs Bolt T-Shirt | 1           |

  Scenario: Remove an added product from the cart page
    Given user is logged in as "standard_user" with password "secret_sauce"
    When user adds "Sauce Labs Backpack" to the cart
    And user opens the shopping cart
    And user removes "Sauce Labs Backpack" from the cart
    Then the cart should be empty
