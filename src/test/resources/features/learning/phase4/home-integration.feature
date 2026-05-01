Feature: Phase 4 Home Integration

  @phase4 @smoke @parallel
  Scenario: Validate home page header and footer in integrated BDD flow
    Given phase4 user opens the home page
    Then phase4 home page header should be visible
    And phase4 home page footer should be loaded
