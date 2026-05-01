Feature: Store Search

  @phase3 @store @regression
  Scenario: Valid search returns product results
    Given user opens the store page
    When user searches for product keyword "shirt"
    Then at least one product title should contain "shirt"

  @phase3 @store @regression
  Scenario: Invalid search shows no-products message
    Given user opens the store page
    When user searches for product keyword "noodles"
    Then store should show no products found message

  @phase3 @store @regression
  Scenario: Valid search returns product results for specific product
    Given user opens the store page
    When user searches for product keyword "jeans"
    Then at least one product title should contain "jeans"