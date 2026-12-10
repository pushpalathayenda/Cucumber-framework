package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;

public class OpportunityPage extends BasePage {

	public OpportunityPage(WebDriver driver) {
		super(driver);
		addobj("opportunities_tab", By.xpath("//a[text()='Opportunities']"));
        addobj("opportunities_view_dropdown", By.xpath("//select[@name='fcf']//option"));
		// TODO Auto-generated constructor stub
     // Create Opportunity Locators (TC16)
      
       
        addobj("new_opportunity_button", By.xpath("//input[@name='new']"));
        addobj("opportunity_name", By.id("opp3"));
        addobj("account_lookup_icon", By.xpath("//img[@title='Account Name Lookup (New Window)']"));
        addobj("results_frame", By.id("resultsFrame"));
        addobj("account_lookup_link", By.xpath("//a[text()='Account1']"));
        addobj("close_date",By.id("opp9"));
        addobj("stage_dropdown", By.id("opp11"));
        addobj("lead_source_dropdown", By.id("opp6"));
        addobj("campaign_lookup_icon", By.xpath("//img[@title='Primary Campaign Source Lookup (New Window)']"));
        addobj("search_frame", By.xpath("//frame[@title='Search']"));
        addobj("go_button", By.xpath("//input[@type='submit']"));
        addobj("save_opportunity_button", By.xpath("//div[@class='pbBottomButtons']//input[@value=' Save ']"));
        addobj("created_opportunity_header", By.xpath("//h2[@class='pageDescription']"));
     // Opportunity Pipeline Report Locators (TC17)
       
        addobj("opportunity_pipeline_link", By.xpath("//a[text()='Opportunity Pipeline']"));
        addobj("pipeline_report_header", By.xpath("//h1[contains(@class,'noSecondHeader') or contains(@class,'pageType')]"));
     // Stuck Opportunities Report Locators (TC18)
        addobj("stuck_opportunities_link", By.xpath("//a[text()='Stuck Opportunities']"));
        addobj("stuck_report_header", By.xpath("//h1[contains(@class,'noSecondHeader') or contains(@class,'pageType')]"));
     // Quarterly Summary Report Locators (TC19)
        addobj("interval_dropdown", By.id("quarter_q"));
        addobj("include_dropdown", By.id("open"));
        addobj("run_report_button", By.xpath("//input[@value='Run Report']"));
        addobj("quarterly_report_header", By.xpath("//h1[contains(@class,'noSecondHeader') or contains(@class,'pageType')]"));




	}
	

}
