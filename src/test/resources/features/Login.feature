Feature: Login Feature
  Background:
    Given Navigate to OrangeHRM webpage


  Scenario: Validate the Login Functionality with Valid Credentials
    When Enter the "https://www.google.com/" username and password
    Then Click Login button

  Scenario: Validate the Login2 Functionality with Valid Credentials
    When Enter the "https://chatgpt.com/" username and password
    Then Click Login button

  Scenario: Validate the Login3 Functionality with Valid Credentials
    When Enter the "https://youtube.com/" username and password
    Then Click Login button
  Scenario: Validate the Login3 Functionality with Valid Credentials
    When Enter the "https://github.com/" username and password
    Then Click Login button