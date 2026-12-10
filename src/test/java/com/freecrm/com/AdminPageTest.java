package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminPageTest extends TestBase {

	@Test
	public void adminCanFindConfiguredUser() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openAdminPage().searchForUsername("Admin"),
				"Searching Admin users should return the configured administrator");
	}
}
