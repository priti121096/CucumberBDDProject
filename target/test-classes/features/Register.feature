Feature: Login to the application
Registered user should be able to login to access details of account

Scenario: create new user functionality
    Given user navigate to register page to create account
    When user enters below details into the field
    |Your_name			|Priti Mozar|
    |Email					|mpriti1210@gamil.com|
    |Password				|Test@123|
    |Password_again |Test@123|
    And click on next step
    Then user should able to get message your account created successfully 
    
    