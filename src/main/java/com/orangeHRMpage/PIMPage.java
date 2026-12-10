package com.orangeHRMpage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage {
	private final WebDriver driver;

	@FindBy(xpath = "//ul[contains(@class, 'oxd-main-menu')]//span[normalize-space()='PIM']/parent::a")
	private WebElement pimMenu;

	@FindBy(linkText = "Add Employee")
	private WebElement addEmployeeLink;

	@FindBy(name = "firstName")
	private WebElement firstNameInput;

	@FindBy(name = "lastName")
	private WebElement lastNameInput;

	@FindBy(xpath = "(//div[@class='orangehrm-employee-form']//input[starts-with(@class,'oxd-input oxd-input')])[4]")
	private WebElement employeeIdInput;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submitButton;

	public PIMPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean addEmployee(String firstName, String lastName, String employeeId) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
		wait.until(ExpectedConditions.elementToBeClickable(addEmployeeLink)).click();
		wait.until(ExpectedConditions.visibilityOf(firstNameInput)).sendKeys(firstName);
		lastNameInput.sendKeys(lastName);
		employeeIdInput.sendKeys(employeeId);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-form-loader")));
		wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
		return wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//h6[normalize-space()='Personal Details']"))).isDisplayed();
	}
}
