package com.freecrm.com;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PIMPageTest extends TestBase {

	@DataProvider(name = "employees")
	public Object[][] employeeData() {
		return new Object[][] {
			{"Steve", "Smith", "21"},
			{"Joe", "Root", "25"},
			{"Virat", "Kohli", "18"},
			{"MS", "Dhoni", "07"}
		};
	}

	@Test(dataProvider = "employees")
	public void employeeCanBeAddedWithEmployeeId(String firstName, String lastName, String employeeId)
			throws IOException {
		Assert.assertTrue(loginToOrangeHrm().openPIMPage().addEmployee(firstName, lastName, employeeId),
				"Adding an employee should open the Personal Details page");
	}
}
