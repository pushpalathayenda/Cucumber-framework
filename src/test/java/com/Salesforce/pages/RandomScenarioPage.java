package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;

public class RandomScenarioPage extends BasePage {

	    public RandomScenarioPage(WebDriver driver) {
	        super(driver);

	        // Home Tab & User Profile Link (TC34)
	        addobj("home_tab", By.xpath("//a[text()='Home']"));
	        addobj("user_profile_link", By.xpath("//h1[@class='currentStatusUserName']//a"));
	        addobj("user_profile_header", By.xpath("//span[@id='tailBreadcrumbNode']"));
	     // Edit Profile & Verify Updated Last Name (TC35)
	        addobj("home_tab", By.xpath("//a[text()='Home']"));
	        addobj("user_profile_link", By.xpath("//h1[@class='currentStatusUserName']//a"));
	        addobj("edit_profile_icon", By.xpath("//a[contains(@class,'contactInfoLaunch')]//img"));
	        addobj("contact_info_frame", By.xpath("//iframe[@id='contactInfoContentId']"));
	        addobj("about_tab", By.xpath("//li[@id='aboutTab']//a"));
	        addobj("last_name_field", By.xpath("//input[@id='lastName']"));
	        addobj("save_all_button", By.xpath("//input[@value='Save All']"));
	        addobj("user_profile_header", By.xpath("//span[@id='tailBreadcrumbNode']"));
	        addobj("user_menu_label", By.xpath("//span[@id='userNavLabel']"));
	     // Tab Customization (TC36)
	        addobj("all_tabs_icon", By.xpath("//li[@id='AllTab_Tab']//a"));
	        addobj("customize_my_tabs", By.xpath("//input[@name='customize']"));
	        addobj("selected_tabs_dropdown", By.xpath("//select[@id='duel_select_1']"));
	        addobj("remove_tab_button", By.xpath("//img[@title='Remove']"));
	        addobj("save_tabs_button", By.xpath("//input[@name='save']"));
	        addobj("user_menu", By.xpath("//span[@id='userNavLabel']"));
	        addobj("username",By.id("username"));
	   	 addobj("password",By.id("password"));
	   	addobj("login",By.id("Login"));
	        addobj("logout", By.xpath("//a[text()='Logout']"));
	        addobj("tab_bar", By.xpath("//ul[@id='tabBar']"));
	     // Blocking an Event in Calendar (TC37)
	        addobj("home_tab", By.xpath("//a[text()='Home']"));
	        addobj("current_date_link", By.xpath("//span[@class='pageDescription']//a"));
	        addobj("time_8pm_link", By.xpath("//a[contains(text(),'8:00 PM')]"));
	        addobj("subject_combo_icon", By.xpath("//img[@class='comboboxIcon']"));
	       // addobj("combo_other_link", By.xpath("//a[@href='javascript:pickValue(4);']"));
	        addobj("combo_other_link", By.xpath("//a[@href='javascript:pickValue(4);']"));
	        addobj("end_time_field", By.xpath("//input[@id='EndDateTime_time']"));
	        addobj("end_time_9pm", By.xpath("//div[@id='simpleTimePicker']//div[@id='timePickerItem_42']"));
	        addobj("save_event_button", By.xpath("(//input[@value=' Save '])[1]"));
	        addobj("created_event_link", By.xpath("//a//span[text()='Other']"));
	        // Blocking a Recurring Event in Calendar (TC38)
	        addobj("home_tab", By.xpath("//a[text()='Home']"));
	        addobj("current_date_link", By.xpath("//span[@class='pageDescription']//a"));
	        addobj("time_4pm_link", By.xpath("//a[contains(text(),'4:00 PM')]"));
	        addobj("subject_combo_icon", By.xpath("//img[@class='comboboxIcon']"));
	        addobj("combo_other_link", By.xpath("//a[@href='javascript:pickValue(4);']"));
	        addobj("end_time_field", By.id("EndDateTime_time"));
	        addobj("recurrence_checkbox", By.id("IsRecurrence"));
	        addobj("weekly_radio_button", By.id("rectypeftw"));
	        addobj("recurrence_end_date", By.id("RecurrenceEndDateOnly"));
	        addobj("save_event_button", By.xpath("(//input[@value=' Save '])[1]"));
	        addobj("created_event_link", By.xpath("//a//span[text()='Other']"));
	        
	    }    }
	      