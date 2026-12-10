package com.freecrm.com;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRMpage.DirectoryPage;

public class DirectoryPageTest extends BasePageTest {

	@Test
	public void directoryProvidesEmployeeSearch() {
		DirectoryPage directoryPage = homePage.openDirectoryPage();
		Assert.assertTrue(directoryPage.isEmployeeSearchAvailable(),
				"Directory should display the employee-name search");
	}
}
