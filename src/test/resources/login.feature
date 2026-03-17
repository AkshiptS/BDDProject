Feature: OrangeHRM Login

  Scenario: Login with valid credentials
    Given user is on OrangeHRM login page
    When user enters username "Admin" and password "admin123"
    And clicks on login button
    Then user should be navigated to dashboard