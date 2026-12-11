package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class TimePage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By EMPLOYEE_NAME_LABEL = By.xpath("//label[normalize-space()='Employee Name']");

	public TimePage(WebDriver driver) {
		super(driver);
	}

	public boolean isTimePageDisplayed() {
		waitForText(PAGE_TITLE, "Time");
		return getText(PAGE_TITLE).equals("Time");
	}

	public boolean isEmployeeTimesheetSearchAvailable() {
		waitForText(PAGE_TITLE, "Time");
		return isDisplayed(EMPLOYEE_NAME_LABEL);
	}
}
