@SalesforceRandomscenario
Feature: RandomScenarios
Background:
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button

@TC33
Scenario: Verify FirstName LastName link on Home page navigates to User Profile
 Given user is on "RandomScenarioPage"
When user wait and click on "home_tab" link
Then verify "user_profile_link" displays "pushpalatha YENDA"
When user wait and click on "user_profile_link" link
Then verify "user_profile_header" displays "pushpalatha YENDA" 

@TC34
Scenario: Verify edited Last Name is updated at various places
  Given user is on "RandomScenarioPage"
  When user wait and click on "home_tab" link
  And user wait and click on "user_profile_link" link
  And user wait and click on "edit_profile_icon" link
  And user switches to frame "contact_info_frame"
  And user wait and click on "about_tab" link
  And user entered the text in textbox "last_name_field" value as "Yenda"
  And user wait and click on "save_all_button" button
  And user switches back to default content
  Then verify "user_profile_header" displays "pushpalatha Yenda"
  And verify "user_menu_label" displays "pushpalatha Yenda"
  
  @TC35
Scenario: Verify the tab customization
  Given user is on "RandomScenarioPage"
  When user wait and click on "all_tabs_icon" link
  And user wait and click on "customize_my_tabs" button
  And user selects "Reports" from dropdown "selected_tabs_dropdown"
  And user wait and click on "remove_tab_button" button
  And user wait and click on "save_tabs_button" button
  And user wait and click on "user_menu" link
  And user wait and click on "logout" link
  Given user is on "LoginPage"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button
Given user is on "RandomScenarioPage"
Then verify "tab_bar" does not display "Reports"

@TC36
Scenario: Blocking an event in the calendar
  Given user is on "RandomScenarioPage"
  When user wait and click on "home_tab" link
  And user wait and click on "current_date_link" link
  And user wait and click on "time_8pm_link" link
  And user wait and click on "subject_combo_icon" link
  Then user switches to new window
  And user wait and click on "combo_other_link" link
  Then  user switches back to main window
  And user wait and click on "save_event_button" button
  And user wait and click on "end_time_field" link
  And user wait and click on "end_time_9pm" link
  And user wait and click on "save_event_button" button
  Then verify "created_event_link" displays "Other"
  
  @TC37
Scenario: Blocking a recurring event in the calendar
  Given user is on "RandomScenarioPage"
  When user wait and click on "home_tab" link
  And user wait and click on "current_date_link" link
  And user wait and click on "time_4pm_link" link
  And user wait and click on "subject_combo_icon" link
  And user switches to new window
  And user wait and click on "combo_other_link" link
  And user switches back to main window
  And user entered the text in textbox "end_time_field" value as "10:00 PM"
  And user wait and click on "recurrence_checkbox" button
  And user wait and click on "weekly_radio_button" button
  And user entered the text in textbox "recurrence_end_date" value as "12/22/2026"
  And user wait and click on "save_event_button" button
  Then verify "created_event_link" displays "Other"