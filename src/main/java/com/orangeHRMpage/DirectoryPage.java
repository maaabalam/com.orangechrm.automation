package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class DirectoryPage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By EMPLOYEE_NAME_LABEL = By.xpath("//label[normalize-space()='Employee Name']");
	private static final By EMPLOYEE_NAME_INPUT = By.cssSelector("input[placeholder='Type for hints...']");
	private static final By FIRST_EMPLOYEE_SUGGESTION = By.cssSelector(".oxd-autocomplete-option");
	private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
	private static final By DIRECTORY_CARDS = By.cssSelector(".orangehrm-directory-card");

	public DirectoryPage(WebDriver driver) {
		super(driver);
	}

	public boolean isEmployeeSearchAvailable() {
		waitForText(PAGE_TITLE, "Directory");
		return isDisplayed(EMPLOYEE_NAME_LABEL);
	}

	public boolean searchForEmployee(String employeeName) {
		enterText(EMPLOYEE_NAME_INPUT, employeeName);
		clickOn(FIRST_EMPLOYEE_SUGGESTION);
		clickOn(SEARCH_BUTTON);
		return isDisplayed(DIRECTORY_CARDS);
	}
}
