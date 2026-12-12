package com.orangeHRMpage;

import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Driverutility.Base;
import com.orangehrm.utilities.EmployeeIdValidator;
import com.orangehrm.utilities.ExcelTestDataReader;

public class PIMPage extends Base {
	private static final String WORKBOOK_PATH = "src/test/resources/testdata/PIMData.xlsx";
	private static final String WORKSHEET_NAME = "PIMData";
	private static final By PIM_MENU = By.xpath(
			"//ul[contains(@class, 'oxd-main-menu')]//span[normalize-space()='PIM']/parent::a");
	private static final By ADD_EMPLOYEE_LINK = By.linkText("Add Employee");
	private static final By FIRST_NAME_INPUT = By.name("firstName");
	private static final By LAST_NAME_INPUT = By.name("lastName");
	private static final By EMPLOYEE_ID_FIELD = By.xpath(
			"//label[normalize-space()='Employee Id']/ancestor::div[contains(@class, 'oxd-input-group')]//input");
	private static final By EMPLOYEE_LIST_LINK = By.linkText("Employee List");
	private static final By ADD_EMPLOYEE_SAVE_BUTTON = By.xpath("//button[normalize-space()='Save']");
	private static final By EMPLOYEE_NAME_FILTER = By.cssSelector("input[placeholder='Type for hints...']");
	private static final By SUBMIT_BUTTON = By.cssSelector("button[type='submit']");
	private static final By RESULTS_TABLE_BODY = By.cssSelector(".oxd-table-body");
	private static final By PERSONAL_DETAILS_TITLE = By.xpath("//h6[normalize-space()='Personal Details']");
	private static final By FORM_LOADER = By.cssSelector(".oxd-form-loader");
	private static final By EMPLOYEE_RESULT_ROWS = By.cssSelector(".oxd-table-card");
	private static final By DELETE_CONFIRMATION_BUTTON = By.xpath("//button[normalize-space()='Yes, Delete']");
	private static final By TOAST_MESSAGE = By.cssSelector(".oxd-text--toast-message");

	public PIMPage(WebDriver driver) {
		super(driver);
	}

	public boolean addEmployeeForTestCase(String testMethodName) throws IOException {
		Map<String, String> testData = ExcelTestDataReader.getTestDataForTestCase(
				testMethodName, WORKBOOK_PATH, WORKSHEET_NAME);
		return addEmployee(
				ExcelTestDataReader.getRequiredValue(testData, "FirstName", testMethodName),
				ExcelTestDataReader.getRequiredValue(testData, "LastName", testMethodName),
				ExcelTestDataReader.getRequiredValue(testData, "EmployeeId", testMethodName));
	}

	public boolean deleteExistingEmployeeForTestCase(String testMethodName) throws IOException {
		Map<String, String> testData = ExcelTestDataReader.getTestDataForTestCase(
				testMethodName, WORKBOOK_PATH, WORKSHEET_NAME);
		return deleteEmployeeIfExists(
				ExcelTestDataReader.getRequiredValue(testData, "EmployeeId", testMethodName));
	}

	public boolean isEmployeePresentForTestCase(String testMethodName) throws IOException {
		Map<String, String> testData = ExcelTestDataReader.getTestDataForTestCase(
				testMethodName, WORKBOOK_PATH, WORKSHEET_NAME);
		return isEmployeePresentById(
				ExcelTestDataReader.getRequiredValue(testData, "EmployeeId", testMethodName));
	}

	public boolean deleteEmployeeForTestCase(String testMethodName) throws IOException {
		Map<String, String> testData = ExcelTestDataReader.getTestDataForTestCase(
				testMethodName, WORKBOOK_PATH, WORKSHEET_NAME);
		return deleteEmployeeById(
				ExcelTestDataReader.getRequiredValue(testData, "EmployeeId", testMethodName));
	}

	public boolean searchEmployeeByNameForTestCase(String testMethodName) throws IOException {
		Map<String, String> testData = ExcelTestDataReader.getTestDataForTestCase(
				testMethodName, WORKBOOK_PATH, WORKSHEET_NAME);
		return searchEmployeeByName(ExcelTestDataReader.getRequiredValue(testData, "FirstName", testMethodName)
				+ " " + ExcelTestDataReader.getRequiredValue(testData, "LastName", testMethodName));
	}

	public boolean addEmployee(String firstName, String lastName, String employeeId) {
		EmployeeIdValidator.validate(employeeId);
		clickOn(PIM_MENU);
		clickOn(ADD_EMPLOYEE_LINK);
		clearText(FIRST_NAME_INPUT);
		clearText(LAST_NAME_INPUT);
		clearText(EMPLOYEE_ID_FIELD);
		enterText(FIRST_NAME_INPUT, firstName);
		enterText(LAST_NAME_INPUT, lastName);
		enterText(EMPLOYEE_ID_FIELD, employeeId);
		waitUntilInvisible(FORM_LOADER);
		clickOn(ADD_EMPLOYEE_SAVE_BUTTON);
		return waitForText(TOAST_MESSAGE, "Successfully Saved")
				&& isDisplayed(PERSONAL_DETAILS_TITLE);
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

	public boolean isEmployeePresentById(String employeeId) {
		EmployeeIdValidator.validate(employeeId);
		return containsEmployeeId(searchEmployeeListById(employeeId), employeeId);
	}

	public boolean deleteEmployeeIfExists(String employeeId) {
		return !isEmployeePresentById(employeeId) || deleteEmployeeById(employeeId);
	}

	public boolean deleteEmployeeById(String employeeId) {
		EmployeeIdValidator.validate(employeeId);
		String tableText = searchEmployeeListById(employeeId);
		if (!containsEmployeeId(tableText, employeeId)) {
			return false;
		}

		By matchingDeleteButton = By.xpath("//div[contains(@class, 'oxd-table-card')]"
				+ "[.//div[normalize-space()='" + employeeId + "']]"
				+ "//button[contains(@class, 'oxd-icon-button')][last()]");
		clickOn(matchingDeleteButton);
		clickOn(DELETE_CONFIRMATION_BUTTON);
		return waitForText(TOAST_MESSAGE, "Successfully Deleted");
	}

	private String searchEmployeeListById(String employeeId) {
		clickOn(PIM_MENU);
		clickOn(EMPLOYEE_LIST_LINK);
		clearText(EMPLOYEE_ID_FIELD);
		enterText(EMPLOYEE_ID_FIELD, employeeId);
		clickOn(SUBMIT_BUTTON);
		isDisplayed(RESULTS_TABLE_BODY);
		return getText(RESULTS_TABLE_BODY);
	}

	private boolean containsEmployeeId(String tableText, String employeeId) {
		for (String cellText : tableText.split("\\R")) {
			if (employeeId.equals(cellText.trim())) {
				return true;
			}
		}
		return false;
	}

}
