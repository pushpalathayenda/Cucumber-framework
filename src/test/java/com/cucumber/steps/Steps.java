package com.cucumber.steps;

import java.util.List;

import org.junit.Assert;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;
import com.cucumber.Base.BaseTest;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;

public class Steps extends BaseTest{
	BasePage page;
	@Given("user launched the application")
	public void user_launched_the_application() {
	    // Write code here that turns the phrase above into concrete actions
		driver=launchApplication();
		
	}
	@Given("user is on {string}")
	public void user_is_on(String pagename) {
		//page=(driver);
		String packageName="com.Salesforce.pages";
		String className=packageName+"."+pagename;
		try {
			page=(BasePage)Class.forName(className).getDeclaredConstructor(WebDriver.class).newInstance(driver);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
	}
	@When("user entered the email id in textbox {string} value as {string}")
	public void user_entered_the_email_id_in_texbox_emailid_value_as(String elementname,String value) 
	{
	    page.enter_value_in_textbox(elementname,value);
	}
	@When("user entered the password in textbox {string} value as {string}")
	public void user_entered_the_password_in_textbox_value_as(String elementname, String value) {
	    
		page.enter_value_in_textbox(elementname,value);
	}
	@Then("user click on {string} link")
	public void user_click_on_link(String elementname) {
		page.waitforElement(elementname);
	    page.clickonButton(elementname);
	}
	@When("user click on {string} button")
	public void user_click_on_button(String elementname) {
		  page.waitforElement(elementname);
		    page.clickonButton(elementname);
	}

@Then("user wait and click on {string} button")
	public void user_wait_and_click_on_button(String elementname) {
	    page.waitforElement(elementname);
	    page.clickonButton(elementname);
	}

@Then("user wait and click on {string} link")
public void user_wait_and_click_on_link(String elementname) {
	page.waitforElement(elementname);
    page.clickonButton(elementname);
}
@Then("user wait and click on {string} checkbox")
	public void user_wait_and_click_on_checkbox(String elementname) {
	    page.waitforElement(elementname);
	    page.clickonButton(elementname);
	}

@Then("verify {string} displays {string}")
public void verify_displays(String elementname,String expectedmessage) {
   String actual=page.getElementText(elementname);
   Assert.assertTrue("Expected message is not found! Actual text: "+actual,
           actual.contains(expectedmessage));
}
@Then("verify {string} contains:")
public void verify_contains(String elementName,DataTable dataTable) {
	  List<String> expectedoptions = dataTable.asList();
	List<String>actualoptions=page.getoptions(elementName);
	Assert.assertTrue("List mataches with actual list:"+actualoptions,actualoptions.containsAll(expectedoptions));
	
}

@Then("user switches to frame {string}")
public void user_switches_to_frame(String elementname) {
	page.switchToFrame(elementname);
}

@When("user entered the text in textbox {string} value as {string}")
public void user_entered_the_text_in_textbox_value_as(String elementname, String value) {
	page.enter_value_in_textbox(elementname,value);
}
@Then("user switches back to default content")
public void user_switches_back_to_default_content() {
    page.switchToDefaultContent();
}
@When("user uploads file in {string} from {string}")
public void user_uploads_file_in(String elementname, String value) {
	page.enter_value_in_textbox(elementname,value);
}
@When("user selects {string} from dropdown {string}")
public void user_selects_from_dropdown(String visibleText, String elementName) {
	 page.selectByVisibleText(elementName, visibleText);
}
@Then("verify {string} contains tab {string}")
public void verify_contains_tab(String elementName, String expectedTab) {
	Assert.assertTrue("Tab [" + expectedTab + "] was not found in [" + elementName + "]",
            page.isTextPresentInDropdown(elementName, expectedTab));
}

@When("user hovers mouse over {string}")
public void user_hovers_mouse_over(String elementname) {
    page.hoverOverElement(elementname);
}
@Then("user switches to new window")
public void user_switches_to_new_window() {
	page.switchToNewWindow();
}
@Then("verify window title contains {string}")
public void verify_window_title_contains(String expectedTitle) {
	 String actualTitle = page.getPageTitle();
	    Assert.assertTrue(
	        "Expected window title to contain [" + expectedTitle + "] but found: [" + actualTitle + "]",
	        actualTitle.contains(expectedTitle)
	    );
	}

@When("user closes current window and switches back to main window")
public void user_closes_current_window_and_switches_back_to_main_window() {
	page.closeCurrentAndSwitchToMainWindow();
}
@When("user switches back to main window")
public void user_switches_back_to_main_window() {
	 page.switchToMainWindow();

	   
	}




@Then("verify {string} is displayed")
public void verify_is_displayed(String elementName) {
	 Assert.assertTrue(elementName + " is not displayed on the page!",
	            page.isElementDisplayed(elementName));
}

@When("user accepts the alert popup")
public void user_accepts_the_alert_popup() {
    page.acceptAlertPopup();
}
@Then("verify {string} does not display {string}")
public void verify_does_not_display(String elementName, String expectedText) {
    String actualText = page.getElementText(elementName);
    Assert.assertFalse(actualText.contains(expectedText));
}



@After
	public void teardown(Scenario scenario) throws InterruptedException
	{
		byte[] screenshot=null;
		screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenshot, "image/png",scenario.getName());
	
		driver.quit();
		driver=null;
		Thread.sleep(2000);
	}
}

