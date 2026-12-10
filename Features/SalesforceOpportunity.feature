@Opportunitiesmodule
Feature: Salesforce Opportunities Functionality

Background:
	
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button
Given user is on "OpportunityPage"
@TC15
Scenario: Validate Opportunities dropdown options

When user wait and click on "opportunities_tab" link
Then verify "opportunities_view_dropdown" contains:

	| All Opportunities |
	|Closing Next Month|
	|Closing This Month|
	|My Opportunities|
	|New Last Week|
	|New This Week|
	|Private|
	|Opportunity Pipeline|
	|Recently Viewed Opportunities|
	|Won|

   @TC16
Scenario: Create a New Opportunity with Account and Campaign Lookups

When user wait and click on "opportunities_tab" link
And user wait and click on "new_opportunity_button" button
And user entered the text in textbox "opportunity_name" value as "Opp3"
And user wait and click on "account_lookup_icon" button
And user switches to new window
And user switches to frame "results_frame"
And user wait and click on "account_lookup_link" link
And user switches back to main window
And user entered the text in textbox "close_date" value as "12/17/2026"
And user selects "Needs Analysis" from dropdown "stage_dropdown"
And user selects "Phone Inquiry" from dropdown "lead_source_dropdown"
And user wait and click on "campaign_lookup_icon" button
And user switches to new window
And user switches to frame "search_frame"
And user wait and click on "go_button" button
And user closes current window and switches back to main window
And user wait and click on "save_opportunity_button" button
Then verify "created_opportunity_header" displays "Opp3"

 @TC17
Scenario: Test Opportunity Pipeline Report in Salesforce

When user wait and click on "opportunities_tab" link
And user wait and click on "opportunity_pipeline_link" link
Then verify "pipeline_report_header" displays "Opportunity Pipeline"

  @TC18
Scenario: Test Stuck Opportunities Report in Salesforce

When user wait and click on "opportunities_tab" link
And user wait and click on "stuck_opportunities_link" link
Then verify "stuck_report_header" displays "Stuck Opportunities"

@TC19
Scenario: Test Quarterly Summary Report in Salesforce

When user wait and click on "opportunities_tab" link
And user selects "Current and Next FQ" from dropdown "interval_dropdown"
And user selects "Open Opportunities" from dropdown "include_dropdown"
And user wait and click on "run_report_button" button
Then verify "quarterly_report_header" displays "Opportunity Report"


