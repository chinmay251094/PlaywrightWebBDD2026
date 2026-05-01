Feature: Framework BDD Smoke

    @framework @smoke @account
    Scenario: Account login form shell is visible
        Given framework user opens the account page
        Then user should be displayed username field
        And user should be displayed password field
        And user should be displayed login button

    @framework @smoke @account
    Scenario Outline: Invalid login shows error
        Given framework user opens the account page
        When user logs in with username "<username>" and password "<password>"
        Then user should be displayed error on invalid login
        And error text should contain "<errorSnippet>"

        Examples:
            | username     | password         | errorSnippet |
            | invalid_user | invalid_password | is not registered |
