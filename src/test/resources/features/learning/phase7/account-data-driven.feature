Feature: Phase 7 Account Data-Driven Login

  @phase7 @regression @data
  Scenario Outline: Invalid login messages from excel-driven credentials
    Given phase7 user opens the account page
    When phase7 user logs in using excel row "<testCaseId>" from sheet "LoginData"
    Then phase7 account should show login error containing expected text from excel

    Examples:
      | testCaseId                |
      | TC_LOGIN_INVALID_USER     |
      | TC_LOGIN_INVALID_EMAIL    |
      | TC_LOGIN_INVALID_USER1    |
      | TC_LOGIN_INVALID_PASSWORD |

