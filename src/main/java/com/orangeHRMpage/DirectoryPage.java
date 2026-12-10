package com.orangeHRMpage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DirectoryPage {
	private final WebDriver driver;

	public DirectoryPage(WebDriver driver) {
		this.driver = driver;
	}

	public boolean isEmployeeSearchAvailable() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElementLocated(
				By.cssSelector(".oxd-topbar-header-title h6"), "Directory"));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Employee Name']"))).isDisplayed();
	}
}
