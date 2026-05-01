Feature: Home Page Basics

  @phase3 @home @smoke
  Scenario: Home page shows header and footer
    Given user opens the home page
    Then home page header menu should be visible
    And home page footer section should be loaded
