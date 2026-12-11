package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class LeavePage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By LEAVE_LIST_TITLE = By.xpath("//h5[normalize-space()='Leave List']");
	private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
	private static final By RESULTS_TABLE_BODY = By.cssSelector(".oxd-table-body");

	public LeavePage(WebDriver driver) {
		super(driver);
	}

	public boolean isLeaveListDisplayed() {
		waitForText(PAGE_TITLE, "Leave");
		return isDisplayed(LEAVE_LIST_TITLE);
	}

	public boolean searchLeaveListWithDefaultFilters() {
		clickOn(SEARCH_BUTTON);
		return isDisplayed(RESULTS_TABLE_BODY);
	}
}
