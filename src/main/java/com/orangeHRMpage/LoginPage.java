package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.Driverutility.Base;

public class LoginPage extends Base {
	private static final By USERNAME_INPUT = By.name("username");
	private static final By PASSWORD_INPUT = By.name("password");
	private static final By SUBMIT_BUTTON = By.cssSelector("button[type='submit']");

	public LoginPage(WebDriver driver, String url) {
		super(driver);
		maximizeWindow();
		goToWebsite(url);
	}
	
	public HomePage login(String username, String password) {
		enterText(USERNAME_INPUT, username);
		enterText(PASSWORD_INPUT, password);
		clickOn(SUBMIT_BUTTON);
		return new HomePage(getDriver());
	}
}