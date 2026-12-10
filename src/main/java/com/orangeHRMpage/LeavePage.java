package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class LeavePage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By LEAVE_LIST_TITLE = By.xpath("//h5[normalize-space()='Leave List']");

	public LeavePage(WebDriver driver) {
		super(driver);
	}

	public boolean isLeaveListDisplayed() {
		waitForText(PAGE_TITLE, "Leave");
		return isDisplayed(LEAVE_LIST_TITLE);
	}
}
