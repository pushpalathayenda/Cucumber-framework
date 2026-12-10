package com.cucumber.Base;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.datatable.DataTable;

public class BasePage {
	WebDriver driver;
	
	   public BasePage( WebDriver driver)
		{
			this.driver=driver;
		}

	HashMap<String,By> objectrepo=new HashMap<String,By>();
	public void addobj(String elementname,By element)
	{
		objectrepo.put(elementname,element);
	}
	
	
	public void enter_value_in_textbox(String elementname,String value)
	{  waitforElement(elementname);
	    WebElement element=getElement(elementname);
		element.clear();
		element.sendKeys(value);
	}
	public void clickonButton(String elementname)
	{
		WebElement element=getElement(elementname);
	
		element.click();
	}

	private WebElement getElement(String elementname)
	{
		By by=objectrepo.get(elementname);
	     WebElement element=driver.findElement(by);
		
		return element;
	}
	
	public String getElementText(String elementName) {
	    waitforElement(elementName);
	    WebElement element = getElement(elementName);
	    if (element.getTagName().equalsIgnoreCase("select")) {
	        Select select = new Select(element);
	        return select.getFirstSelectedOption().getText().trim();
	    }
	    return element.getText().trim();
	}
	

	public void waitforElement(String elementname) {
		// TODO Auto-generated method stub
		By by=objectrepo.get(elementname);
		WebDriverWait wait=new WebDriverWait(driver,10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	List<String> actualList = new ArrayList<>();
    


	public List<String> getoptions(String elementName) {
		waitforElement(elementName);
		List<String> actualList = new ArrayList<>();
		By by=objectrepo.get(elementName);
		List<WebElement>actuals=driver.findElements(by);
		for (WebElement actualoption : actuals) {
	        String s1 = actualoption.getText().trim();
	        if (!s1.isEmpty()) {
	            actualList.add(s1);
	        }
	    }
	    return actualList;
	}
	public void switchToFrame(String elementName) {
	    By by = objectrepo.get(elementName); // Use your HashMap variable name
	    WebDriverWait wait = new WebDriverWait(driver,10);
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(by));
	}

	public void switchToDefaultContent() {
	    driver.switchTo().defaultContent();
	}

	public void hoverOverElement(String elementName) {
	    waitforElement(elementName);
	    WebElement element = getElement(elementName);
	    Actions actions = new Actions(driver);
	    actions.moveToElement(element).perform();
	}

	public void selectByVisibleText(String elementName, String visibleText) {
	    waitforElement(elementName);
	    WebElement element = getElement(elementName);
	    Select dropdown = new Select(element);
	    dropdown.selectByVisibleText(visibleText);
	}

	public boolean isTextPresentInDropdown(String elementName, String expectedText) {
	    waitforElement(elementName);
	    WebElement element = getElement(elementName);
	    Select select = new Select(element);
	    for (WebElement opt : select.getOptions()) {
	        if (opt.getText().trim().contains(expectedText)) {
	            return true;
	        }
	    }
	    return false;
	}

	public void switchToNewWindow() {
	    String mainWindow = driver.getWindowHandle();
	    Set<String> allWindows = driver.getWindowHandles();
	    for (String handle : allWindows) {
	        if (!handle.equals(mainWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	}

	public String getPageTitle() {
	    return driver.getTitle();
	}
	public boolean isElementDisplayed(String elementName) {
	    waitforElement(elementName);
	    WebElement element = getElement(elementName);
	    return element.isDisplayed();
	}

	public void closeCurrentAndSwitchToMainWindow() {
	    String currentWindow = driver.getWindowHandle();
	    Set<String> allWindows = driver.getWindowHandles();
	    driver.close();
	    for (String handle : allWindows) {
	        if (!handle.equals(currentWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	}
	public void switchToMainWindow() {
		/*iterator is a pointer point to just before first windowhandle so ,next() will fetch the
		first elemnt in the set*/
	    String mainWindow = driver.getWindowHandles().iterator().next();
	    driver.switchTo().window(mainWindow);
	}
	public String getCurrentPageUrl(String expectedUrlPart) {
	    WebDriverWait wait = new WebDriverWait(driver,10);
	    wait.until(ExpectedConditions.urlContains(expectedUrlPart));
	    return driver.getCurrentUrl();
	}
	public void acceptAlertPopup() {
	    WebDriverWait wait = new WebDriverWait(driver,10);
	   
	    Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	    alert.accept();
	}



}


