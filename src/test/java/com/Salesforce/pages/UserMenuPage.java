package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.cucumber.Base.BasePage;

public class UserMenuPage extends BasePage{
	
	public UserMenuPage(WebDriver driver)
	{
		super(driver);
	
		addobj("usermenu",By.id("userNavButton"));
		addobj("usermenu_options",By.xpath("//div[@id='userNav-menuItems']/a"));
		addobj("My Profile",By.xpath("//a[text()='My Profile']"));
		addobj("editprofile",By.xpath("//a[@class='contactInfoLaunch editLink']//img[@alt='Edit Profile']"));
		addobj("profile_iframe",By.id("contactInfoContentId"));
		addobj("about_tab",By.xpath("//a[contains(text(),'About')]"));
		addobj("last_name",By.id("lastName"));
		addobj("save_all",By.xpath("//input[@value='Save All']"));
		addobj("post_link", By.xpath("//span[text()='Post']"));
		addobj("post_iframe", By.xpath("//iframe[@title='Rich Text Editor, publisherRichTextEditor']"));
		addobj("post_textarea", By.xpath("//*[@contenteditable='true']"));
		addobj("share_button", By.id("publishersharebutton"));
		addobj("posted_text", By.xpath("(//span[@class='feeditemtext cxfeeditemtext'])[1]"));
		 addobj("file_link", By.xpath("//span[@class='publisherattachtext ' and text()='File']"));
	        addobj("upload_from_computer", By.xpath("//a[text()='Upload a file from your computer']"));
	        addobj("choose_file_input", By.id("chatterFile"));
	        addobj("posted_file_name", By.xpath("(//div[contains(@class,'contentTitleLink')]//a)[1]"));
            addobj("share_button",By.id("publishersharebutton"));
	       
	        addobj("profile_photo_area", By.xpath("//span[@id='displayBadge']"));
	        addobj("add_photo_link", By.xpath("//a[@id='uploadLink' and text()='Update']"));
	        addobj("upload_photo_iframe", By.xpath("//iframe[@id='uploadPhotoContentId']"));
	        addobj("photo_file_input", By.xpath("//form[contains(@id,'uploadFileForm')]//input[@type='file' and contains(@id,'uploadFileForm')]"));
	        addobj("photo_save_button_1", By.xpath("//input[@type='submit' and contains(@id,'uploadFileForm:uploadBtn')]"));
	        addobj("photo_save_button_2", By.xpath("//input[contains(@id,'save')]"));
	     // My Settings Navigation
	   
	        addobj("my_settings", By.xpath("//a[text()='My Settings']"));

	        // Personal -> Login History
	        addobj("personal_link", By.xpath("//span[text()='Personal']"));
	        addobj("login_history_link", By.id("LoginHistory_font"));
	        addobj("download_login_history", By.xpath("//a[contains(text(),' login history')]"));

	        // Display & Layout -> Customize My Tabs
	        addobj("display_and_layout", By.id("DisplayAndLayout_font"));
	        addobj("customize_tabs", By.id("CustomizeTabs_font"));
	        addobj("custom_app_dropdown", By.id("p4"));
	        addobj("available_tabs", By.id("duel_select_0"));
	        addobj("add_tab_button", By.xpath("//img[@title='Add']"));
	        addobj("selected_tabs", By.id("duel_select_1"));
	        addobj("save_tabs_button", By.xpath("//input[@class='btn primary']")); 

	        // Calendar & Reminders -> Activity Reminders
	        addobj("calendar_and_reminders", By.id("CalendarAndReminders_font"));
	        addobj("reminders_link", By.id("Reminders_font"));
	        addobj("open_test_reminder", By.id("testbtn"));
	     // Add this line inside UserMenuPage(WebDriver driver)
	        addobj("developer_console", By.xpath("//div[@id='userNav-menuItems']//a[text()='Developer Console']"));
	     // Add this line inside UserMenuPage(WebDriver driver)
	        addobj("logout", By.xpath("//div[@id='userNav-menuItems']//a[text()='Logout']"));

	    }
	}
	