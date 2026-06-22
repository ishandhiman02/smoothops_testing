package com.smoothops.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.smoothops.actiondriver.ActionDriver;
import com.smoothops.base.BaseClass;

public class HomePage {

	private final ActionDriver actionDriver;

	private final By selectPackingStationHeader = By.xpath("//h5[text()='Select Packing Station']");
	private final By userIDButton;
	private final By logoutButton = By.xpath("//span[text()='Sign Out']");
	private final By SmoothOpsLogo = By.xpath("//span[@class='ant-menu-title-content']//img");

	public HomePage(WebDriver driver) {
		this.actionDriver = BaseClass.getActionDriver();
		this.userIDButton = By.xpath("//span[@class='ant-menu-title-content' and text()='"
				+ BaseClass.getProp().getProperty("username") + "']");
	}
	
	//Method to verify if selectPackingStationHeader is visible
	public boolean isselectPackingStationHeaderVisible() {
		return actionDriver.isDisplayed(selectPackingStationHeader);
	}
	
	//Method to verify if SmoothOps logo is visible
	public boolean verifySmoothOpslogo() {
		return actionDriver.isDisplayed(SmoothOpsLogo);
	}
	
	//Method to perform logout Operation
	public void logOut() {
		actionDriver.click(userIDButton);
		actionDriver.click(logoutButton); 
	}


}
