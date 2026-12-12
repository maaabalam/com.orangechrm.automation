package com.orangehrm.Driverutility;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public abstract class Base{
	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private  WebDriverWait wait;

	public Base(WebDriver driver) {
		Base.driver.set(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public Base(String browser) {
		if (browser == null || browser.isBlank()) {
			throw new IllegalArgumentException("Browser must be configured");
		}

		switch (browser.trim().toLowerCase(Locale.ROOT)) {
		case "chrome":
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--lang=en-US");
			options.addArguments("--window-size=1920,1080");
			driver.set(new ChromeDriver(options));
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
			break;
		case "firefox":
			driver.set(new FirefoxDriver());
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
			break;
		case "edge":
			driver.set(new EdgeDriver());
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30));
			break;
		default:
			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}
	}

	public void goToWebsite(String url) {
		if (url == null || url.isBlank()) {
			throw new IllegalArgumentException("Website URL must be configured");
		}
		driver.get().get(url);
	}

	public void maximizeWindow() {
		driver.get().manage().window().maximize();
	}

	public void clickOn(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();
	}

	public void enterText(By locator, String text) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.sendKeys(text);
	}

	public void clearText(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
		wait.until(driver -> {
			String value = driver.findElement(locator).getDomProperty("value");
			return value != null && value.isEmpty();
		});
	}

	public void selectFromDropdown(By locator, String optionToSelect) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		Select select = new Select(element);
		select.selectByVisibleText(optionToSelect);
	}

	public String getText(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}

	public boolean isDisplayed(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
	}

	public boolean waitForText(By locator, String expectedText) {
		return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expectedText));
	}

	public void waitUntilInvisible(By locator) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public List<String> getAllVisibleText(By locator) {
		List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		List<String> elementsText = new ArrayList<String>();
		for (WebElement element : elements) {
			elementsText.add(element.getText());
		}
		return elementsText;
	}

	protected WebDriver getDriver() {
		return driver.get();
	}

	public static void closeDriver() {
		WebDriver currentDriver = driver.get();
		if (currentDriver != null) {
			try {
				currentDriver.quit();
			} finally {
				driver.remove();
			}
		}
	}
}
