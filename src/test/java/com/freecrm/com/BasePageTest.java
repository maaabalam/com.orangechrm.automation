package com.freecrm.com;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.orangeHRMpage.HomePage;
import com.orangeHRMpage.LoginPage;
import com.orangehrm.Driverutility.Base;

public abstract class BasePageTest {
	protected HomePage homePage;

	@BeforeClass
	public void loginBeforePageTest() {
		homePage = new LoginPage().login();
	}

	@AfterClass(alwaysRun = true)
	public void closeBrowserAfterPageTest() {
		if (Base.driver != null) {
			Base.driver.quit();
			Base.driver = null;
		}
	}
}
