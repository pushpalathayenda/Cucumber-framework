@UsermenuDropdownFeature
Feature: Usermenu dropdown module

Background:
Given user launched the application
Given user is on "LoginPage"
Then  user click on "loginwithUsenameLink" link
When user click on "clearusernametextbox" link
When user entered the email id in textbox "username" value as "pushpalatha.yenda.1981b8920d3d@agentforce.com"
Then user wait and click on "login" button 
When  user entered the password in textbox "password" value as "Lathamurali@123" 
And user click on "login" button
Given user is on "UserMenuPage"


@TC5
Scenario: Validate user menu dropdown options
    
    When user wait and click on "usermenu" link
    Then verify "usermenu_options" contains:

      | My Profile                     |
      | My Settings                    |
      | Developer Console              |
      | Switch to Lightning Experience |
      | Logout                         |
      
@TC6
Scenario: Validate my profile option

When user wait and click on "usermenu" link
Then user click on "My Profile" link
Then user wait and click on "editprofile" button
Then user switches to frame "profile_iframe"
Then user click on "about_tab" link
When user entered the text in textbox "last_name" value as "YENDA"
And user wait and click on "save_all" button
Then user switches back to default content
When user wait and click on "post_link" link
Then user switches to frame "post_iframe"
When user entered the text in textbox "post_textarea" value as "I entered text here through automation"
Then user switches back to default content
And user wait and click on "share_button" button
Then verify "posted_text" displays "I entered text here through automation"
When user wait and click on "file_link" link
 And user wait and click on "upload_from_computer" button
When user uploads file in "choose_file_input" from "C:\\Users\\pushp\\OneDrive\\Pictures\\Screenshot 2026-10-15 155612.PNG"
And user wait and click on "share_button" button
When user hovers mouse over "profile_photo_area"
When user hovers mouse over "add_photo_link"
 And user wait and click on "add_photo_link" link
Then user switches to frame "upload_photo_iframe"
When user uploads file in "photo_file_input" from "C:\\Users\\pushp\\OneDrive\\Pictures\\Screenshot 2026-10-15 155612.PNG"
And user wait and click on "photo_save_button_1" button
And user wait and click on "photo_save_button_2" button
Then user switches back to default content

@TC7
Scenario: Validate My Settings options
When user wait and click on "usermenu" link
When user wait and click on "my_settings" link

 # --- Personal -> Login History (.csv check & download) ---
 When user wait and click on "personal_link" link
 And user wait and click on "login_history_link" link
 Then verify "download_login_history" displays ".csv"
 When user wait and click on "download_login_history" link

    # --- Display & Layout -> Customize My Tabs ---
 When user wait and click on "display_and_layout" link
And user wait and click on "customize_tabs" link
And user selects "Salesforce Chatter" from dropdown "custom_app_dropdown"
And user selects "Reports" from dropdown "available_tabs"
 And user wait and click on "add_tab_button" button
 Then verify "selected_tabs" contains tab "Reports"
When user wait and click on "save_tabs_button" button

    # --- Calendar & Reminders -> Open Test Reminder ---
When user wait and click on "calendar_and_reminders" link
And user wait and click on "reminders_link" link
 And user wait and click on "open_test_reminder" button

  @TC8
  Scenario: Validate Developer Console window from User Menu
    Given user is on "UserMenuPage"
    When user wait and click on "usermenu" link
    Then verify "usermenu_options" contains:

      | My Profile        |
      | My Settings       |
      | Developer Console |
      | Logout            |

    When user wait and click on "developer_console" link
    Then user switches to new window
    Then verify window title contains "Developer Console"
     When user closes current window and switches back to main window
    Then verify "usermenu" is displayed

  @TC9
  Scenario: Validate Logout option from User Menu
    When user wait and click on "usermenu" link
    Then verify "usermenu_options" contains:

      | My Profile        |
      | My Settings       |
      | Developer Console |
      | Logout            |

    Then user wait and click on "logout" link
      

    
