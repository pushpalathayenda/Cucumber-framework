@SalesforceContactsModule
Feature: contact module
Background:
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button
Given user is on "ContactsPage"
  When user wait and click on "contacts" link
@TC25
Scenario: Create New Contact in Contacts Page
 
  And user wait and click on "new_contact" button
  And user entered the text in textbox "contact_last_name" value as "ABCDEFGG"
  And user entered the text in textbox "contact_account_name" value as "SalesforceTNG"
  And user wait and click on "save_contact" button
  Then verify "created_contact_header" displays "ABCDEFGG"
  
@TC26
Scenario: Create New View in Contacts Page

And user wait and click on "create_new_view" link
And user entered the text in textbox "view_name" value as "TestContactView5"
And user entered the text in textbox "view_unique_name" value as "TestContactView5"
And user wait and click on "save_view" button
Then verify "contact_list_view_dropdown" displays "TestContactView5"
@TC27
Scenario: Check Recently Created contacts in Contacts Page
  And user selects "Recently Created" from dropdown "recent_contacts_dropdown"
  Then verify "recent_contacts_dropdown" displays "Recently Created"

@TC28
Scenario: Check My Contacts view in the Contact Page
  And user selects "My Contacts" from dropdown "contacts_view_dropdown"
  Then verify "contact_list_view_dropdown" displays "My Contacts"
  
  @TC29
Scenario: View a Contact in the Recent Contact Frame
  And user wait and click on "recent_contact_name" link
  Then verify "contact_detail_header" displays "ABCDEFGG"
  @TC30
Scenario: Verify error message when View Name is missing in Create New View
  
  And user wait and click on "create_new_view" link
  And user entered the text in textbox "view_unique_name" value as "EFGHIj"
  And user wait and click on "save_view" button
  Then verify "view_name_error" displays "Error: You must enter a value"
  
  @TC31
Scenario: Verify Cancel button works fine in Create New View
 

  And user wait and click on "create_new_view" link
  And user entered the text in textbox "view_name" value as "ABCDEF"
  And user entered the text in textbox "view_unique_name" value as "EFGHIJ"
  And user wait and click on "cancel_view" button
  Then verify "contacts_home_header" displays "Home"
@TC32
Scenario: Verify Save and New button works in New Contact page
  
  And user wait and click on "new_contact" button
  And user entered the text in textbox "contact_last_name" value as "TSNGHH"
  And user entered the text in textbox "contact_account_name" value as "SalesforceTNG"
  And user wait and click on "save_and_new_contact" button
  Then verify "new_contact_edit_header" displays "New Contact"