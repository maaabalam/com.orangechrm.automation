package com.orangeHRMpage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RecruitmentPage {
	private final WebDriver driver;

	public RecruitmentPage(WebDriver driver) {
		this.driver = driver;
	}

	public boolean isCandidatesPageDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(
				By.cssSelector(".oxd-topbar-header-title h6"), "Recruitment"));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//h5[normalize-space()='Candidates']"))).isDisplayed();
	}
}
