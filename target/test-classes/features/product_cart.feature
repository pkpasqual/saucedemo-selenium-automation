@cart
Feature: Product Catalog and Cart Management

  Background:
    Given the user is logged in to the application

  @smoke
  Scenario: Product and cart synchronization
    When the user adds a product to the cart
    Then the cart badge should show "1" item
    When the user removes the product from the cart
    Then the cart badge should not be displayed

  @regression
  Scenario: Add multiple products and remove one from the cart
    When the user adds "Sauce Labs Backpack" and "Sauce Labs Bolt T-Shirt" to the cart
    And the user views the cart
    And the user removes "Sauce Labs Bolt T-Shirt" from the cart
    Then the cart should only contain "Sauce Labs Backpack"

  @regression
  Scenario: Verify cart total calculation
    When the user adds the following products to the cart:
      | Sauce Labs Backpack     |
      | Sauce Labs Bolt T-Shirt |
    And the user completes the first step of checkout with valid information
    Then the checkout summary should display the correct item total, tax, and grand total

  @regression
  Scenario: Cart persists across navigation
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the details page for "Sauce Labs Fleece Jacket"
    Then the cart badge should still show "1" item
    When the user returns to the product catalog
    Then the cart badge should still show "1" item
