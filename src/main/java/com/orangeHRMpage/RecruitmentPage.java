package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class RecruitmentPage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By CANDIDATES_TITLE = By.xpath("//h5[normalize-space()='Candidates']");

	public RecruitmentPage(WebDriver driver) {
		super(driver);
	}

	public boolean isCandidatesPageDisplayed() {
		waitForText(PAGE_TITLE, "Recruitment");
		return isDisplayed(CANDIDATES_TITLE);
	}
}
