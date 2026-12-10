@LoginFeature
Feature: login to Salesforce application

Background:
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link



@TC1
Scenario: Login Error messsage
When user click on "clearusernametextbox" link
Given user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
When user wait and click on "login" button  
When user entered the password in textbox "password" value as " " 
And user click on "login" button

@TC2
Scenario: Login with valid credentials
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button

@TC3
Scenario: validating rememberme functionality
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button
When user entered the password in textbox "password" value as "Lathamurali@123" 
Then user wait and click on "remember me" checkbox
And user wait and click on "login" button
Then user wait and click on "usermenu" link
And user wait and click on "logout" button
Then user wait and click on "remember me" checkbox

@TC4A
Scenario: Forgotpassword TestCase

When user click on "forgotpassword" link
When user entered the email id in textbox "forgot_username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "continue" button
Then verify "reset_message" displays "sent you an email with a link to finish resetting your password."

@TC4B
Scenario:  Validate Login Error Message TestCase
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "123"
And user wait and click on "login" button
Then verify "error_message" displays "Please enter your password."



