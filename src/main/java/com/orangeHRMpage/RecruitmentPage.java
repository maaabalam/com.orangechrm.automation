package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class RecruitmentPage extends Base {
	private static final By PAGE_TITLE = By.cssSelector(".oxd-topbar-header-title h6");
	private static final By CANDIDATES_TITLE = By.xpath("//h5[normalize-space()='Candidates']");
	private static final By ADD_CANDIDATE_BUTTON = By.xpath("//button[normalize-space()='Add']");
	private static final By FIRST_NAME_INPUT = By.name("firstName");
	private static final By SAVE_BUTTON = By.xpath("//button[normalize-space()='Save']");
	private static final By REQUIRED_FIELD_ERROR = By.cssSelector(".oxd-input-field-error-message");

	public RecruitmentPage(WebDriver driver) {
		super(driver);
	}

	public boolean isCandidatesPageDisplayed() {
		waitForText(PAGE_TITLE, "Recruitment");
		return isDisplayed(CANDIDATES_TITLE);
	}

	public boolean candidateFormShowsRequiredValidation() {
		clickOn(ADD_CANDIDATE_BUTTON);
		isDisplayed(FIRST_NAME_INPUT);
		clickOn(SAVE_BUTTON);
		return isDisplayed(REQUIRED_FIELD_ERROR);
	}
}
