package com.orangeHRMpage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LeavePage {
	private final WebDriver driver;

	public LeavePage(WebDriver driver) {
		this.driver = driver;
	}

	public boolean isLeaveListDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(
				By.cssSelector(".oxd-topbar-header-title h6"), "Leave"));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//h5[normalize-space()='Leave List']"))).isDisplayed();
	}
}
