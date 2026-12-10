package com.orangeHRMpage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TimePage {
	private final WebDriver driver;

	public TimePage(WebDriver driver) {
		this.driver = driver;
	}

	public boolean isTimePageDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.textToBePresentInElementLocated(
				By.cssSelector(".oxd-topbar-header-title h6"), "Time"));
	}
}
