Feature: Login to the application
Registered user should be able to login to access details of account

Scenario: login to application with valid email address
    Given user navigates to login page
    When user enters valid email address "pritimozar1210@gmail.com"
    And click on the continue
    Then  user should get new window for password
    When user enters valid password "Test@123"
    And clcik on sign in
    Then user should able to login 
    
Scenario: login to application with valid email address
    Given user navigates to login page
    When user enters Invalid email address "abc12345@gmail.com"
    And click on the continue
    Then  user will get message you are new in amazon
    
    
    