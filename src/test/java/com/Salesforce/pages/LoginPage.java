package com.Salesforce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.Base.BasePage;

public class LoginPage extends BasePage{
	
public LoginPage(WebDriver driver)
{
	super(driver);
	//addobj("username", By.xpath("//input[@id='username' and @type='email']"));
     addobj("loginwithUsenameLink",By.xpath("//a[text()='Log In with Username']"));
 addobj("clearusernametextbox",By.xpath("//img[@class='clearicon']"));
    addobj("username",By.xpath("//input[@id='username'and not(@type='hidden')]"));
	 addobj("password",By.id("password"));
	addobj("login",By.id("Login"));
	addobj("remember me",By.xpath("//input[@name='rememberUn']"));
	addobj("usermenu",By.id("userNav"));
	addobj("logout",By.xpath("//a[text()='Logout']"));
	addobj("forgotpassword",By.id("forgot_password_link"));
	 addobj("forgot_username", By.id("un"));
    addobj("continue",By.id("continue"));
    addobj("reset_message", By.xpath("//p[@class='senttext mb12'][1]"));
    addobj("error_message",By.id("error"));
  
}	
	
}
