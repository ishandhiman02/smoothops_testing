package com.smoothops.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.smoothops.actiondriver.ActionDriver;
import com.smoothops.base.BaseClass;


public class LoginPage{

	private final ActionDriver actionDriver;

	private final By userNameField = By.id("email");
	private final By passwordField = By.xpath("//input[@type='password']");
	private final By loginButton = By.xpath("//button[span='Sign In']");
	private final By errorMessage = By.xpath("//div[contains(@class,'ant-typography') and contains(text(),'Invalid')]");

	//Initialize the ActionDriver object by passingWebDriver instance
//	public LoginPage(WebDriver driver ) {
//		this.actionDriver = new ActionDriver(driver);
//	}
	
	public LoginPage(WebDriver driver) {
		 this.actionDriver = BaseClass.getActionDriver();
	}

	// Method to perform login
	public void login(String userName, String password) {
		actionDriver.enterText(userNameField, userName);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginButton);
	}

	// Method to check if error message is displayed
	public boolean isErrorMessageDisplayed() {
		return actionDriver.isDisplayed(errorMessage);
	}

	// Method to get the text from error message
	public String getErrorMessageText() {
		return actionDriver.getText(errorMessage);
	}

	// Method verify if error is correct or not
	public boolean verifyErrorMessage(String expectedError) {
		return actionDriver.compareText(errorMessage, expectedError);
	}

}
