Feature: Login to shopping cart application
  Scenario: Successful login with valid credentials
    Given user is on the landing page of shopping cart app
    When user clicks the login button
    And user enters the email "adhotre@gmail.com"
    And user enters the password "aishwarya"
    When user clicks on login button
    Then user navigated to home page of shopping cart app

  Scenario Outline: Unsuccessful login with invalid credentials
    Given user is on the landing page of shopping cart app
    When user clicks the login button
    And user enters the email "<email>"
    And user enters the password "<password>"
    When user clicks on login button
    Then user should see an error message "<error_message>"
      Examples:
        | email       | password | error_message                        |
        | a@gmail.com | aish     | Your email or password is incorrect! |
        | b@gmail.com | aish     | Your email or password is incorrect! |
    
