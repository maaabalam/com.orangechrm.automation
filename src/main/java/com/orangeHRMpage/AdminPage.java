package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class AdminPage extends Base {
	private static final By SYSTEM_USERS_HEADING = By.xpath("//h5[normalize-space()='System Users']");
	private static final By USERNAME_INPUT = By.xpath(
			"//label[normalize-space()='Username']/ancestor::div[contains(@class, 'oxd-input-group')]//input");
	private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
	private static final By RESULT_ROWS = By.cssSelector(".oxd-table-card");
	private static final By NO_RECORDS_MESSAGE = By.xpath("//span[normalize-space()='No Records Found']");

	public AdminPage(WebDriver driver) {
		super(driver);
	}

	public boolean searchForUsername(String username) {
		isDisplayed(SYSTEM_USERS_HEADING);
		clearText(USERNAME_INPUT);
		enterText(USERNAME_INPUT, username);
		clickOn(SEARCH_BUTTON);
		return waitForText(RESULT_ROWS, username);
	}

	public boolean searchForUnknownUsername(String username) {
		isDisplayed(SYSTEM_USERS_HEADING);
		clearText(USERNAME_INPUT);
		enterText(USERNAME_INPUT, username);
		clickOn(SEARCH_BUTTON);
		return isDisplayed(NO_RECORDS_MESSAGE);
	}
}
