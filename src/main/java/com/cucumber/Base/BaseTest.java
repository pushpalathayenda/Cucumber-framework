package com.cucumber.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.cucumber.utility.PropertiesFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	 protected static WebDriver driver;
	 protected PropertiesFile properties=new PropertiesFile();
		public   WebDriver launchApplication()
		{
			
			if(driver==null)
			{
				WebDriverManager.chromedriver().setup();
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--user-data-dir=C:\\salesforcechrome");
				options.addArguments("--profile-directory=Profile 1");  // or "Profile 1"
			     driver=new ChromeDriver(options);
	             driver.manage().window().maximize();
	             driver.manage().deleteAllCookies();
		       String applicationurl=properties.getproperties("url");
		driver.get(applicationurl);
		
				
		}
			return driver;
}
}
