package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class DirectoryPage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By EMPLOYEE_NAME_LABEL = By.xpath("//label[normalize-space()='Employee Name']");

	public DirectoryPage(WebDriver driver) {
		super(driver);
	}

	public boolean isEmployeeSearchAvailable() {
		waitForText(PAGE_TITLE, "Directory");
		return isDisplayed(EMPLOYEE_NAME_LABEL);
	}
}
