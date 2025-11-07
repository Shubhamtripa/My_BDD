Feature: ShoppersStackLogin
  @Smoke @Regression
  Scenario: Validate shopper can login using valid credentials
    Given Browser is open and URL navigated
    And Login page will be displayed
    And Shopper Login is displayed
    When User enters "sidd@gmail.com" and "Sufi@123"
    And clicks on login button
    Then Shopper should be successfully logged in
    And browser must be close

  @Smoke @Regression
  Scenario: Validate Merchant can login using valid credentials
    Given Browser is open and URL navigated
    And Login page will be displayed
    And Merchant Login is displayed
    When User enters "qa_merchantlogin@gmail.com" and "Password@123"
    And clicks on login button
    Then Merchant should be successfully logged in
    And browser must be close

  @Regression
  Scenario: Validate Admin can login using valid credentials
    Given Browser is open and URL navigated
    And Login page will be displayed
    And Admin Login is displayed
    When User enters "qa_testadmindell@gmail.com" and "Password@123"
    And clicks on login button
    Then Admin should be successfully logged in
    And browser must be close
