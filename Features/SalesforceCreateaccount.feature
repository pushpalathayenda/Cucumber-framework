@CreateAccountfeature
Feature: create Account
Background:
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button
Given user is on "CreateAccountPage"

@TC10
Scenario: validate new create Account page

When user wait and click on "accounts_tab" link
 And user wait and click on "new_account_button" button
And user entered the text in textbox "account_name" value as "SalesforceTNG"
And user selects "Technology Partner" from dropdown "account_type_dropdown"
 And user selects "High" from dropdown "customer_priority_dropdown"
And user wait and click on "save_account_button" button
Then verify "created_account_name" displays "SalesforceTNG"

@TC11
Scenario: Create a new Account View in Salesforce
 When user wait and click on "accounts_tab" link
  And user wait and click on "create_new_view_link" link
 And user entered the text in textbox "view_name" value as "Salesforce_Account2"
And user entered the text in textbox "view_unique_name" value as "Salesforce_Account2"
And user wait and click on "save_view_button" button
Then verify "view_list_dropdown" contains tab "Salesforce_Account2"

@TC12
  Scenario: Edit an existing Account View in Salesforce
   
    When user wait and click on "accounts_tab" link
    And user selects "All Accounts" from dropdown "view_dropdown"
    And user wait and click on "edit_view_link" link
    And user selects "Account Name" from dropdown "filter_field_dropdown"
    And user selects "equals" from dropdown "filter_operator_dropdown"
    And user entered the text in textbox "filter_value_input" value as "a"
    And user selects "Last Activity" from dropdown "available_fields_dropdown"
    And user wait and click on "add_field_button" button
    And user wait and click on "save_edit_view_button" button
    Then verify "view_table_headers" displays "Last Activity"
    
  @TC13
  Scenario: Merge Accounts in Salesforce

When user wait and click on "accounts_tab" link
And user wait and click on "merge_accounts_link" link
 And user entered the text in textbox "search_account_input" value as "Acc"
And user wait and click on "find_accounts_button" button
And user wait and click on "next_button" button
And user wait and click on "merge_button" button
And user accepts the alert popup
Then verify "accounts_home_header" is displayed

  @TC14
  Scenario: Create Account Report with Last Activity greater than 30 days

 When user wait and click on "accounts_tab" link
 And user wait and click on "last_activity_report_link" link
And user wait and click on "date_field_dropdown_icon" button
And user wait and click on "date_field_options" button


And user wait and click on "from_date_calendar_icon" button
 And user wait and click on "from_today_button" button
 And user wait and click on "to_date_calendar_icon" button
 And user wait and click on "to_today_button" button
And user wait and click on "save_report_button" button
 And user entered the text in textbox "report_name_input" value as "Report2"
 And user wait and click on "report_unique_name_input" button
And user wait and click on "save_and_run_report_button" button
Then verify "generated_report_header" is displayed

