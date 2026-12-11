package com.freecrm.com;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.orangeHRMpage.HomePage;
import com.orangeHRMpage.LoginPage;
import com.orangehrm.Driverutility.Base;
import com.orangehrm.utilities.PropertiesFileLoad;

public abstract class TestBase {
	protected WebDriver driver;

	@BeforeMethod(alwaysRun = true)
	public void setUpBrowser() throws IOException {
		TestDriver testDriver = new TestDriver(PropertiesFileLoad.getProperty("browser"));
		driver = testDriver.getWebDriver();
	}

	protected HomePage loginToOrangeHrm() throws IOException {
		return new LoginPage(driver, PropertiesFileLoad.getEnvironmentUrl()).login(
				PropertiesFileLoad.getProperty("username"), PropertiesFileLoad.getProperty("password"));
	}

	@AfterMethod(alwaysRun = true)
	public void tearDownBrowser() {
		Base.closeDriver();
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
