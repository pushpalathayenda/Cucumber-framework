package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;

public class CreateAccountPage extends BasePage {

	public CreateAccountPage(WebDriver driver) {
		super(driver);
		addobj("accounts_tab", By.xpath("//a[text()='Accounts']"));
        addobj("new_account_button", By.xpath("//td[@class='pbButton']//input[@name='new']"));
        addobj("account_name", By.id("acc2"));
        addobj("account_type_dropdown", By.id("acc6"));
        addobj("customer_priority_dropdown", By.id("00NjV00000YWqcc"));
        addobj("save_account_button", By.xpath("//input[@tabindex='36']"));
        addobj("created_account_name", By.id("acc2_ileinner"));
      
        addobj("create_new_view_link", By.xpath("//a[text()='Create New View']"));
        addobj("view_name", By.id("fname"));
        addobj("view_unique_name", By.id("devname"));
        addobj("save_view_button", By.xpath("//div[@class='pbHeader']//input[@name='save']"));
        addobj("view_list_dropdown", By.xpath("//select[@class='title']"));
     // Edit View Locators
        addobj("accounts_tab", By.xpath("//a[text()='Accounts']"));
        addobj("view_dropdown", By.xpath("//select[@title='View:']"));
        addobj("edit_view_link", By.xpath("//a[text()='Edit']"));
        addobj("filter_field_dropdown", By.id("fcol1"));
        addobj("filter_operator_dropdown", By.id("fop1"));
        addobj("filter_value_input", By.id("fval1"));
        addobj("available_fields_dropdown", By.id("colselector_select_0"));
        addobj("add_field_button", By.xpath("//a[@id='colselector_select_0_right']"));
        addobj("save_edit_view_button", By.xpath("//input[@data-uidsfdc='5']"));
        addobj("view_table_headers", By.xpath("//div[contains(@class,'x-grid3-header')]"));

     // Merge Accounts Locators
       
        addobj("merge_accounts_link", By.xpath("//a[text()='Merge Accounts']"));
        addobj("search_account_input", By.id("srch"));
        addobj("find_accounts_button", By.xpath("//input[@value='Find Accounts']"));
        addobj("next_button", By.xpath("(//input[@value=' Next '])[1]"));
        addobj("merge_button", By.xpath("(//input[@value=' Merge '])[1]"));
        addobj("accounts_home_header", By.xpath("//h1[contains(@class,'pageType')]"));
     // Create Account Report Locators (TC14)
       
        addobj("last_activity_report_link",By.xpath("//a[contains(text(),' last activity > 30 days')]"));
        addobj("date_field_dropdown_icon", By.id("ext-gen149"));
        addobj("date_field_options",By.xpath("//div[text()='Created Date']"));
        addobj("from_date_calendar_icon", By.id("ext-gen153"));
        addobj("from_today_button", By.xpath("//button[text()='Today']"));
        addobj("to_date_calendar_icon", By.id("ext-gen155"));
        addobj("to_today_button", By.xpath("(//button[text()='Today'])[2]"));
        addobj("save_report_button", By.xpath("//button[text()='Save']"));
        addobj("report_name_input", By.id("saveReportDlg_reportNameField"));
        addobj("report_unique_name_input", By.id("saveReportDlg_DeveloperName"));
        addobj("save_and_run_report_button", By.xpath("//button[text()='Save and Run Report']"));
        addobj("generated_report_header", By.xpath("//h1[contains(@class,'noSecondHeader') or contains(@class,'pageType')]"));


	}

	
}
