package com.freecrm.listeners;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.orangehrm.utilities.PropertiesFileLoad;

public final class ExtentReportManager {
	private static final Path REPORT_DIRECTORY = Paths.get("target", "extent-reports");
	private static final Path REPORT_FILE = REPORT_DIRECTORY.resolve("ExtentReport.html");
	private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
	private static volatile ExtentReports reports;

	private ExtentReportManager() {
	}

	public static synchronized void initialize() {
		if (reports != null) {
			return;
		}

		try {
			Files.createDirectories(REPORT_DIRECTORY);
		} catch (IOException e) {
			throw new IllegalStateException("Unable to create Extent Reports output directory", e);
		}

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_FILE.toString());
		sparkReporter.config().setDocumentTitle("OrangeHRM Test Results");
		sparkReporter.config().setReportName("OrangeHRM UI Automation");
		sparkReporter.config().setTheme(Theme.STANDARD);

		reports = new ExtentReports();
		reports.attachReporter(sparkReporter);
		reports.setSystemInfo("Project", "OrangeHRM UI Automation");
		reports.setSystemInfo("Environment", PropertiesFileLoad.getEnvironment());
	}

	public static ExtentTest createTest(String testName) {
		ExtentTest test = getReports().createTest(testName);
		CURRENT_TEST.set(test);
		return test;
	}

	public static ExtentTest getTest() {
		ExtentTest test = CURRENT_TEST.get();
		if (test == null) {
			throw new IllegalStateException("No Extent test is associated with the current thread");
		}
		return test;
	}

	public static void removeTest() {
		CURRENT_TEST.remove();
	}

	public static synchronized void flush() {
		if (reports != null) {
			reports.flush();
			reports = null;
		}
	}

	private static ExtentReports getReports() {
		ExtentReports currentReports = reports;
		if (currentReports == null) {
			throw new IllegalStateException("Extent Reports has not been initialized");
		}
		return currentReports;
	}
}
