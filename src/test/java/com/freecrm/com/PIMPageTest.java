package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRMpage.PIMPage;

public class PIMPageTest extends TestBase {
	@Test
	public void verifyEmployeeIsAddedSuccessfully() throws IOException {
		String testMethodName = getCurrentTestMethodName();
		PIMPage pimPage = loginToOrangeHrm().openPIMPage();
		Assert.assertTrue(pimPage.deleteExistingEmployeeForTestCase(testMethodName),
				"An existing employee with this ID should be deleted before adding");
		Assert.assertTrue(pimPage.addEmployeeForTestCase(testMethodName),
				"Adding an employee should display the successful-save confirmation");
		Assert.assertTrue(pimPage.searchEmployeeByNameForTestCase(testMethodName),
				"The employee should be findable in the Employee List by name");
	}

	@Test
	public void verifyEmployeeIsDeletedSuccessfully() throws IOException {
		String testMethodName = getCurrentTestMethodName();
		PIMPage pimPage = loginToOrangeHrm().openPIMPage();
		if (!pimPage.isEmployeePresentForTestCase(testMethodName)) {
			Assert.assertTrue(pimPage.addEmployeeForTestCase(testMethodName),
					"An employee must be created before the deletion test");
		}
		Assert.assertTrue(pimPage.deleteEmployeeForTestCase(testMethodName),
				"Deleting an employee should display the successful-delete confirmation");
		Assert.assertFalse(pimPage.isEmployeePresentForTestCase(testMethodName),
				"The employee should no longer appear in the Employee List");
	}
}
