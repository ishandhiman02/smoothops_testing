package com.smoothops.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.smoothops.base.BaseClass;
import com.smoothops.pages.HomePage;
import com.smoothops.pages.LoginPage;

public class LoginPageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;  //Homepage class ki ref hai
	
	@BeforeMethod
	public void setUpPages() {
 		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test
	public void verifyValidLoginTest() {
		 loginPage.login("ishan_dhiman","Ishan@1234");
		 Assert.assertTrue(homePage.isselectPackingStationHeaderVisible(),"selectPackingStation Header should be visible after successfull login");
		 homePage.logOut();
		 staticWait(2);
	}
	
	@Test
	public void inValidLoginTest() {
		loginPage.login("ishan_dhiman", "Ishan@12344");
		String expectedErrorMessage = "Invalid Credentials";
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage),"Test Failed: Invalid error message");
	}
}
