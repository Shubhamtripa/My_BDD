Feature: CommunityPoll
  Scenario: user should be able to poll after log in
    Given Browser is open and URL is navigated
    When user selects an option in community poll
    Then the option must be recorded
