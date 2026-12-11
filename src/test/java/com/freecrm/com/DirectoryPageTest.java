package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DirectoryPageTest extends TestBase {

	@Test
	public void directoryProvidesEmployeeSearch() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openDirectoryPage().isEmployeeSearchAvailable(),
				"Directory should display the employee-name search");
	}

	@Test
	public void directoryFindsNewlyAddedEmployee() throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openDirectoryPage().searchForEmployee("aniket"),
				"Directory should return an employee matching the search");
	}
}
