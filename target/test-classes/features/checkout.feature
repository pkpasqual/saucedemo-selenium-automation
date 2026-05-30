@checkout
Feature: Checkout Flow

  Background:
    Given the user is logged in to the application
    And the user has added "Sauce Labs Backpack" to the cart

  @smoke
  Scenario: Successful checkout flow
    When the user proceeds to checkout
    And the user enters checkout information with first name "John", last name "Doe", and postal code "12345"
    And the user reviews the checkout summary
    And the user completes the checkout
    Then the user should see a successful checkout confirmation message

  @regression
  Scenario: Checkout form validation
    When the user proceeds to checkout
    And the user attempts to continue without entering first name
    Then the user should see a checkout error "Error: First Name is required"
    When the user enters first name "John" but leaves last name blank
    And the user attempts to continue
    Then the user should see a checkout error "Error: Last Name is required"
    When the user enters last name "Doe" but leaves postal code blank
    And the user attempts to continue
    Then the user should see a checkout error "Error: Postal Code is required"

  @regression
  Scenario: Checkout cancel flow
    When the user proceeds to checkout
    And the user cancels checkout
    Then the user should be returned to the cart page
