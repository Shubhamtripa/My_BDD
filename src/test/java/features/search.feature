Feature: Search
  @Regression @Search
  Scenario Outline: Validate when user enters text in th search text field then the search result must be displayed
    Given Welcome page is displayed
    When user enters "<Search Text>" in search text field
    Then Search results must be displayed

    Examples:
      | Search Text |
      | Computer    |
      | Books       |
