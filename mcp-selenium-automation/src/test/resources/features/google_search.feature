Feature: Google Search Validation
  As a user
  I want to search "Ferrari SF90" page on Google
  So that I can verify search results navigation

  @search @smoke
  Scenario Outline: Search and verify first result
    Given I am on the Google homepage
    When I search for "<query>"
    And I click on the first search result
    Then I should be redirected to the "<query>" official page

    Examples:
      | query                      |
      | Ferrari SF90              |
      | test automation framework |
      | selenium webdriver        |
