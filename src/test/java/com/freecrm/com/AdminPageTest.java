package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRMpage.AdminPage;

public class AdminPageTest extends BasePageTest {

	@Test
	public void adminCanFindConfiguredUser() {
		AdminPage adminPage = homePage.openAdminPage();
		Assert.assertTrue(adminPage.searchForUsername("Admin"),
				"Searching Admin users should return the configured administrator");
	}
}
