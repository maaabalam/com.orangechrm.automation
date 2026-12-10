package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.orangeHRMpage.HomePage;
import com.orangeHRMpage.LoginPage;
import com.orangehrm.Driverutility.Base;

public class orangeTest {
	HomePage homePage;
	
	@Test(priority=1)
	public void validLoginOpensDashboard() {
		homePage = new LoginPage().login();
		Assert.assertTrue(homePage.isDashboardDisplayed(), "Successful login should open the Dashboard");
	}
	
	@Test(priority=2)
	public void verifyTheHomePageMenuItems() {
		Assert.assertTrue(homePage.VerifyLeftHandMenuPresent(), "The left-hand dashboard menu items do not match the expected OrangeHRM list");
	}
	
	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		if (Base.driver != null) {
			Base.driver.quit();
			Base.driver = null;
		}
	}
}
