Feature: Subscribe
  Scenario: user should e able to subscribe to newsletter using valid email
    Given Browser is open and URL is navigated
    When user enter valid email id and clicks on subscribe
    Then user should be able to successfully subscribe