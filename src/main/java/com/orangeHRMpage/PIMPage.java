package com.orangeHRMpage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;

public class PIMPage extends Base {
	private static final By PIM_MENU = By.xpath(
			"//ul[contains(@class, 'oxd-main-menu')]//span[normalize-space()='PIM']/parent::a");
	private static final By ADD_EMPLOYEE_LINK = By.linkText("Add Employee");
	private static final By FIRST_NAME_INPUT = By.name("firstName");
	private static final By LAST_NAME_INPUT = By.name("lastName");
	private static final By EMPLOYEE_ID_INPUT = By.xpath(
			"(//div[@class='orangehrm-employee-form']//input[starts-with(@class,'oxd-input oxd-input')])[4]");
	private static final By EMPLOYEE_LIST_LINK = By.linkText("Employee List");
	private static final By EMPLOYEE_NAME_FILTER = By.cssSelector("input[placeholder='Type for hints...']");
	private static final By SUBMIT_BUTTON = By.cssSelector("button[type='submit']");
	private static final By PERSONAL_DETAILS_TITLE = By.xpath("//h6[normalize-space()='Personal Details']");
	private static final By FORM_LOADER = By.cssSelector(".oxd-form-loader");
	private static final By EMPLOYEE_RESULT_ROWS = By.cssSelector(".oxd-table-card");

	public PIMPage(WebDriver driver) {
		super(driver);
	}

	public boolean addEmployee(String firstName, String lastName, String employeeId) {
		clickOn(PIM_MENU);
		clickOn(ADD_EMPLOYEE_LINK);
		enterText(FIRST_NAME_INPUT, firstName);
		enterText(LAST_NAME_INPUT, lastName);
		enterText(EMPLOYEE_ID_INPUT, employeeId);
		waitUntilInvisible(FORM_LOADER);
		clickOn(SUBMIT_BUTTON);
		return isDisplayed(PERSONAL_DETAILS_TITLE);
	}

	public boolean searchEmployeeByName(String employeeName) {
		clickOn(PIM_MENU);
		clickOn(EMPLOYEE_LIST_LINK);
		enterText(EMPLOYEE_NAME_FILTER, employeeName);
		By matchingSuggestion = By.xpath("//div[contains(@class, 'oxd-autocomplete-option')]"
				+ "/span[normalize-space()='" + employeeName + "']");
		clickOn(matchingSuggestion);
		clickOn(SUBMIT_BUTTON);
		String firstName = employeeName.split("\\s+", 2)[0];
		return waitForText(EMPLOYEE_RESULT_ROWS, firstName);
	}
}
