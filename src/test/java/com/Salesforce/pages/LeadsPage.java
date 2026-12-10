package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;

public class LeadsPage extends BasePage {

	public LeadsPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		
		

		        // Leads Home & View Dropdown (TC20, TC21, TC22)
		// Leads Home & View Dropdown (TC20, TC21, TC22)
		addobj("leads_tab", By.xpath("//a[text()='Leads']"));
		addobj("leads_view_dropdown", By.xpath("//select[@id='fcf']/option"));
		addobj("select_from_dropdown", By.xpath("//select[@id='fcf']"));
		addobj("list_view_dropdown", By.xpath("//select[@name='fcf']"));
		      
		        addobj("go", By.xpath("//span[@class='fBody']//input[@name='go']"));
		        addobj("leads_home_header", By.xpath("//h1[contains(@class,'pageType')]"));

		        // User Menu Logout (TC22)
		        addobj("usermenu", By.id("userNavLabel"));
		        addobj("logout", By.xpath("//div[@id='userNav-menuItems']//a[text()='Logout']"));

		        // New Lead Form (TC24)
		        addobj("new_lead", By.xpath("//input[@name='new']"));
		        addobj("lead_last_name", By.id("name_lastlea2"));
		        addobj("lead_company_name", By.id("lea3"));
		        addobj("save_lead", By.xpath("//td[@id='topButtonRow']//input[@name='save']"));
		      //  addobj("created_lead_header", By.xpath("//h2[@class='topName']"));
		        addobj("created_lead_header", By.xpath("//h2[@class='pageDescription']"));
		    }
		

	}


