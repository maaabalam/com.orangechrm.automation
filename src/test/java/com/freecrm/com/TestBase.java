package com.freecrm.com;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.orangeHRMpage.HomePage;
import com.orangeHRMpage.LoginPage;
import com.orangehrm.Driverutility.Base;
import com.orangehrm.utilities.PropertiesFileLoad;

public abstract class TestBase {
	private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private final ThreadLocal<String> currentTestMethodName = new ThreadLocal<>();

	@BeforeMethod(alwaysRun = true)
	public void setUpBrowser(Method testMethod) throws IOException {
		currentTestMethodName.set(testMethod.getName());
		TestDriver testDriver = new TestDriver(PropertiesFileLoad.getProperty("browser"));
		driver.set(testDriver.getWebDriver());
	}

	protected String getCurrentTestMethodName() {
		String methodName = currentTestMethodName.get();
		if (methodName == null) {
			throw new IllegalStateException("Test method name is unavailable. Ensure @BeforeMethod ran.");
		}
		return methodName;
	}

	protected HomePage loginToOrangeHrm() throws IOException {
		return new LoginPage(driver.get(), PropertiesFileLoad.getEnvironmentUrl()).login(
				PropertiesFileLoad.getProperty("username"), PropertiesFileLoad.getProperty("password"));
	}

	@AfterMethod(alwaysRun = true)
	public void tearDownBrowser() {
		try {
			Base.closeDriver();
		} finally {
			driver.remove();
			currentTestMethodName.remove();
		}
	}

	private static final class TestDriver extends Base {
		private TestDriver(String browser) {
			super(browser);
		}

		private WebDriver getWebDriver() {
			return getDriver();
		}
	}
}
