package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class orangeTest extends TestBase {
	
	@Test(priority=1)
	public void validLoginOpensDashboard() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().isDashboardDisplayed(),
				"Successful login should open the Dashboard");
	}
	
	@Test(priority=2)
	public void verifyTheHomePageMenuItems() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().VerifyLeftHandMenuPresent(),
				"The left-hand dashboard menu items do not match the expected OrangeHRM list");
	}

	@Test(priority=3)
	public void dashboardWidgetsAreVisible() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().areDashboardWidgetsDisplayed(),
				"The dashboard should display the Time at Work and My Actions widgets");
	}
}
