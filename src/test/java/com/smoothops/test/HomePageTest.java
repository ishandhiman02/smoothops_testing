package com.smoothops.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.smoothops.base.BaseClass;
import com.smoothops.pages.HomePage;
import com.smoothops.pages.LoginPage;

public class HomePageTest extends BaseClass {

	private LoginPage loginPage;
	private HomePage homePage;  //Homepage class ki ref hai
	
	@BeforeMethod
	public void setUpPages() {
 		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
	}
	
	@Test
	public void verifySmoothOpsLogo() {
		 loginPage.login("ishan_dhiman","Ishan@1234");
		 Assert.assertTrue(homePage.verifySmoothOpslogo(), "Logo is not visible");
	}
	
}
