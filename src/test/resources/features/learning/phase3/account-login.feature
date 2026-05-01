Feature: Account Login

  @phase3 @account
  Scenario: Account page displays login form for guest user
    Given user opens the account page
    Then account login form should be visible

  @phase3 @account
  Scenario: Invalid credentials show error message
    Given user opens the account page
    When user logs in with username "invalid_username" and password "invalid_password"
    Then account page should show login error

  @phase3 @account @smoke
  Scenario: Login section displays all fields to the user
    Given user opens the account page
    Then account login form should be visible
    Then all fields to login should be displayed to the user