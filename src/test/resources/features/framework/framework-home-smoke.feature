Feature: Framework BDD Smoke

  @framework @smoke @bdd
  Scenario: Framework BDD validates home page shell
    Given framework user opens the home page
    Then framework home page header menu should be visible
    And framework home page footer section should be loaded
