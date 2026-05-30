@auth
Feature: User Authentication

  Background:
    Given the user is on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When the user logs in with valid credentials
    Then the user should be redirected to the product catalog

  @regression
  Scenario: Login failure with invalid credentials
    When the user logs in with invalid credentials
    Then the user should see an authentication error message "Epic sadface: Username and password do not match any user in this service"

  @regression
  Scenario: Locked out user cannot log in
    When the user attempts to log in as a locked out user
    Then the user should see an authentication error message "Epic sadface: Sorry, this user has been locked out."

  @regression
  Scenario: Protected route requires authentication
    When the user attempts to access the product catalog page directly
    Then the user should be redirected to the login page
    And the user should see an authentication error message "Epic sadface: You can only access '/inventory.html' when you are logged in."

  @regression
  Scenario: Error recovery after failed login
    When the user logs in with invalid credentials
    And the user clears the error and logs in with valid credentials
    Then the user should be redirected to the product catalog
