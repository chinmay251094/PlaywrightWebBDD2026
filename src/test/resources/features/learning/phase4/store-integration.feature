Feature: Phase 4 Store Integration

  @phase4 @regression @parallel
  Scenario: Valid search returns product titles
    Given phase4 user opens the store page
    When phase4 user searches keyword "shirt"
    Then phase4 store should return titles containing "shirt"

  @phase4 @regression @parallel
  Scenario: Invalid search shows no-result message
    Given phase4 user opens the store page
    When phase4 user searches keyword "xyzqwerty12345nonsense"
    Then phase4 store should show no-result message

  @phase4 @smoke @parallel
  Scenario: User can go from the store listing to a product detail page
    Given phase4 user opens the store page
    When phase4 user selects a product by "Basic Blue Jeans"
    Then phase4 user should be displayed product details on details page with "Basic Blue Jeans"