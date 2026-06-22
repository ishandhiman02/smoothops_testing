package com.smoothops.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.smoothops.base.BaseClass;
import com.smoothops.utilities.LoggerManager;

public class ActionDriver {
	private final WebDriver driver;
	private final WebDriverWait wait;
	private static final Logger logger = LoggerManager.getLogger(ActionDriver.class);
	
	
	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
		this.wait =new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
//		System.out.println("webdriver instance is created.");
		logger.info("webdriver instance is created.");
	}
	

	//Method to click an element
	public void click(By by) {
		String elementDescription = getElementDescription(by); 
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			logger.info("Clicked an Element -->" +elementDescription);
		} catch (Exception e) {
			System.out.println("Unable to click element : " +e.getMessage());
			logger.error("Unable to click element");
		}
	}
	
	//Method to enter text into input field --Avoid Code duplication
	public void enterText(By by , String value) {
		try {	
			waitForElementToBeVisible(by);
//			driver.findElement(by).clear();
//			driver.findElement(by).sendKeys(value);
			WebElement element = driver.findElement(by);
			element.clear();
			element.sendKeys(value);
			logger.info("Entered Text on:" +getElementDescription(by)+" "+value);
		} catch (Exception e) {
//			System.out.println("unable to enter value in input field: " +e.getMessage() );
			logger.error("unable to enter value in input field: " +e.getMessage() );
		}
	}
	
	//Method to get TExt from input field
	public String getText(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
//		 System.out.println("Unable to get Text: " +e.getMessage());
			logger.error("Unable to get Text: " +e.getMessage());
		 return "";
		}
	}
	
	//Method to Compare two text
	public boolean compareText(By by, String expectedText) {
		try {
			waitForElementToBeVisible(by);
			String actualText = driver.findElement(by).getText();
			if(expectedText.equals(actualText)) {
//				System.out.println("Text are Matching: " +actualText+ "equals to: " +expectedText);
				logger.info("Text are Matching: " +actualText+ "equals to: " +expectedText);
				return true;
			}else {
//				System.out.println("Text are not Matching: " +actualText+ " not equals to: " +expectedText);
				logger.error("Text are not Matching: " +actualText+ " not equals to: " +expectedText);
				return false;
			}
		} catch (Exception e) {
//			System.out.println("Unable to compare Texts: " +e.getMessage());
			logger.error("Unable to compare Texts: " +e.getMessage());
		}
		return false;
	}
	
//	//Method to check if element is displayed
//	public Boolean isDisplayed(By by) {
//		try {
//			waitForElementToBeVisible(by);
//			Boolean isDisplayed= driver.findElement(by).isDisplayed();
//			if(isDisplayed) {
//				System.out.println("Element is visible");
//				return isDisplayed;
//			}else {
//				return isDisplayed;
//			}
//		} catch (Exception e) {
//			System.out.println("Element is not displayed: " +e.getMessage( ));
//			return false;
//		}
//	}
	
//	//Method to check if element isDisplayed --simplified
	public boolean isDisplayed(By by) {
		try {
			waitForElementToBeVisible(by);
			logger.info("Element is displayed:" +getElementDescription(by));
			return driver.findElement(by).isDisplayed();
		} catch (Exception e) {
//			System.out.println("Element is not displayed: " +e.getMessage());
			logger.error("Element is not displayed: " +e.getMessage());
			return false;
		}		
	}
	
	// Wait for the page to load -> wait until page fully gets load
	public void waitForPageLoad(int timeOutInSec) {
	    try {
	        wait.withTimeout(Duration.ofSeconds(timeOutInSec))
	            .until(WebDriver -> ((JavascriptExecutor) WebDriver)
	            .executeScript("return document.readyState")
	            .equals("complete"));

//	        System.out.println("Page loaded successfully."); 
	        logger.info("Page loaded successfully."); 
	    } catch (Exception e) {
//	        System.out.println("Page did not load within " + timeOutInSec + 
//	            " seconds. Exception: " + e.getMessage());
	        logger.error("Page did not load within " + timeOutInSec + 
		            " seconds. Exception: " + e.getMessage());
	    }
	}
	
	//Scroll to an element
	public void scrollToElement(By by) {
		try {
			JavascriptExecutor js =(JavascriptExecutor) driver;
			WebElement element= driver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
//			System.out.println("Unable to locate element: " +e.getMessage());
			logger.error("Unable to locate element: " +e.getMessage());
		}
		
	}
	
	//Wait for element to be clickable
	public void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
//			System.out.println("Element is not clickable: " +e.getMessage());
			logger.error("Unable to locate element: " +e.getMessage());
		}
	}
	 
	//Wait for element to be visible
	public void waitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
//			System.out.println("Element is not visible: " +e.getMessage());
			logger.error("Element is not visible: " +e.getMessage());
		}
	}
	
	//Method to get the Description of an element using By Locator
	public String getElementDescription(By locator) {
	//Check for Null driver or Locaotr to avoid NPE nullPointerException
		if(driver==null)
			return "driver is null";
		if(locator ==null)
			return "locator is null";
		
		try {
			//find the WebElement using the locator
			WebElement element=driver.findElement(locator);
			
			//Get Element Attributes
			String name =element.getDomAttribute("name");
			String id =element.getDomAttribute("id");
			String text=element.getText();
			String className =element.getDomAttribute("class");
			String placeHolder =element.getDomAttribute("placeHolder");
			
			//Return Description based on element attributed
			if(isNotEmpty(name)) {
				return "Element with name:" +name;
			}
			else if(isNotEmpty(id)) {
				return "ELement with id:" +id;
			}
			else if(isNotEmpty(text)) {
				return "Element with text:" +truncate(text, 50);
			}
			else if(isNotEmpty(className)) {
				return "Element with class:" +className;
			}
			else if(isNotEmpty(placeHolder)) {
				return "Element with placeHolder:" +placeHolder;
			}
		} catch (Exception e) {
			logger.error("Unable to Describe the Element" +e.getMessage());
		}
		return "Unable to Describe the Element";
	}
	
	//Utility method to check a string is not null or empty
	private boolean isNotEmpty(String value) {
		//if value is not null and not empty then it return the value
		return value!=null && !value.isEmpty();
	}
	
	//Utility method to truncate klong String
	private String truncate(String value, int maxLength) {
		if(value ==null || value.length()<=maxLength) {
			return value;
		}else 
			return value.substring(0,maxLength) +"....";
	}

}
