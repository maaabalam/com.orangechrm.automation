package com.orangeHRMpage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
	private final WebDriver driver;

	@FindBy(xpath = "//h5[normalize-space()='System Users']")
	private WebElement systemUsersHeading;

	@FindBy(xpath = "//label[normalize-space()='Username']/ancestor::div[contains(@class, 'oxd-input-group')]//input")
	private WebElement usernameInput;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement searchButton;

	public AdminPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean searchForUsername(String username) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(systemUsersHeading));
		usernameInput.clear();
		usernameInput.sendKeys(username);
		searchButton.click();

		List<WebElement> resultRows = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
				By.cssSelector(".oxd-table-card")));
		return resultRows.stream().anyMatch(row -> row.getText().contains(username));
	}
}
