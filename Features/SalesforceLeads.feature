@LeadsModule
Feature: validatingLeadsmodule
Background: 
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button
 Given user is on "LeadsPage"
When user wait and click on "leads_tab" link
@Tc20
Scenario: Validating LeadTab Link 
Then verify "leads_home_header" displays "Leads"

 @TC21
Scenario: Validate Leads View dropdown options
Then verify "leads_view_dropdown" contains:

      | All Open Leads        |
      | My Unread Leads       |
      | Recently Viewed Leads |
      | Today's Leads         |
      | View - Custom 1       |
      | View - Custom 2       |

@TC22
Scenario: Validate Default View after Logout and Re-login

And user selects "Today's Leads" from dropdown "select_from_dropdown"
And user wait and click on "usermenu" link
And user wait and click on "logout" link
And user is on "LoginPage"
When user click on "clearusernametextbox" link
And user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
And user click on "login" button
And user entered the password in textbox "password" value as "Lathamurali@123"
And user wait and click on "login" button

And user is on "LeadsPage"
And user wait and click on "leads_tab" link
Then verify "select_from_dropdown" displays "Today's Leads"

@TC23
Scenario: List item Todays Leads work
 
And user selects "Today's Leads" from dropdown "select_from_dropdown"
And user is on "LeadsPage"
And user wait and click on "leads_tab" link
Then verify "select_from_dropdown" displays "Today's Leads"



@TC24
Scenario: Check New button on Leads Home and Create New Lead
  
  And user wait and click on "new_lead" button
  And user entered the text in textbox "lead_last_name" value as "ABCDEFGH"
  And user entered the text in textbox "lead_company_name" value as "ABCDEFGH"
  And user wait and click on "save_lead" button
  Then verify "created_lead_header" displays "ABCDEFGH"

