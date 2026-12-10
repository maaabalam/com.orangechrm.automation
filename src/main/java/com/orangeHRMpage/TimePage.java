package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class TimePage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");

	public TimePage(WebDriver driver) {
		super(driver);
	}

	public boolean isTimePageDisplayed() {
		waitForText(PAGE_TITLE, "Time");
		return getText(PAGE_TITLE).equals("Time");
	}
}
