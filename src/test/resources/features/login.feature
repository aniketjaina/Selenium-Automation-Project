Feature: Login Functionality

 Scenario: Valid login
  Given user should be on login page
  When user enters valid credentials and click on login button
  Then user should be navigated to home page
  And user can see the logout link on home page


  Scenario: Invalid login
    Given user should be on login page
    When user enters invalid credentials and click on login button
    Then user should be login page
    And user can see the error message




