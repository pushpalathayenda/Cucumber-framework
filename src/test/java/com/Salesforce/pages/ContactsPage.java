package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;

public class ContactsPage extends BasePage {

	public ContactsPage(WebDriver driver) {
		super(driver);
		addobj("contacts", By.xpath("//a[text()='Contacts']"));
		addobj("new_contact", By.xpath("//input[@name='new']"));
		addobj("contact_last_name", By.xpath("//input[@id='name_lastcon2']"));
		addobj("contact_account_name", By.xpath("//input[@id='con4']"));
		addobj("save_contact", By.xpath("(//input[@name='save'])[1]"));
		addobj("created_contact_header", By.xpath("//h2[@class='pageDescription']"));
		
	        addobj("create_new_view", By.xpath("//a[text()='Create New View']"));
	        addobj("view_name", By.xpath("//input[@id='fname']"));
	        addobj("view_unique_name", By.xpath("//input[@id='devname']"));
	        addobj("save_view", By.xpath("(//input[@name='save'])[1]"));
	        addobj("contact_list_view_dropdown", By.xpath("//select[@name='fcf']"));
	      
	        addobj("recent_contacts_dropdown", By.xpath("//select[@id='hotlist_mode']"));
	        addobj("contacts_tab", By.xpath("//a[text()='Contacts']"));
	        addobj("contacts_view_dropdown", By.xpath("//select[@id='fcf']"));
	        addobj("go", By.xpath("//input[@name='go']"));
	        addobj("contact_list_view_dropdown", By.xpath("//select[@name='fcf']"));
	        addobj("contacts_tab", By.xpath("//a[text()='Contacts']"));
	        addobj("recent_contact_name", By.xpath("//table[@class='list']//tr[contains(@class,'dataRow')][1]//th//a"));
	        addobj("contact_detail_header", By.xpath("//h2[@class='pageDescription']"));
	     // Create New View Validation Error (TC31)
	        addobj("contacts_tab", By.xpath("//a[text()='Contacts']"));
	        addobj("create_new_view", By.xpath("//a[text()='Create New View']"));
	        addobj("view_unique_name", By.xpath("//input[@id='devname']"));
	        addobj("cancel_view", By.xpath("(//input[@value='Cancel'])[1]"));
	        addobj("contacts_home_header", By.xpath("//h2[@class='pageDescription']"));
	        addobj("contacts_tab", By.xpath("//a[text()='Contacts']"));
	        addobj("new_contact", By.xpath("//input[@name='new']"));
	        addobj("contact_last_name", By.xpath("//input[@id='name_lastcon2']"));
	        addobj("contact_account_name", By.xpath("//input[@id='con4']"));
	        addobj("save_and_new_contact", By.xpath("(//input[@name='save_new'])[1]"));
	        addobj("new_contact_edit_header", By.xpath("//h2[@class='pageDescription']"));


	}
	
	

}
