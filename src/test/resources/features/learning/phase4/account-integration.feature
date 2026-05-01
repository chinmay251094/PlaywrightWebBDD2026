Feature: Phase 4 Account Integration

  @phase4 @regression @parallel
  Scenario: Invalid login shows account error
    Given phase4 user opens the account page
    Then phase4 account login form should be visible
    When phase4 user logs in with invalid username "invalid_username" and password "invalid_password"
    Then phase4 account should show login error

  @phase4 @smoke @parallel
  Scenario: Account page login UI is usable for a guest user
    Given phase4 user opens the account page
    Then phase4 account login form should be visible
    Then phase4 username field is visible to the user
    Then phase4 password field is visible to the user
    Then phase4 login button is visible to the user
