package com.freecrm.listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

public class TestListener implements ITestListener, ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		ExtentReportManager.initialize();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentReportManager.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		try {
			ExtentReportManager.getTest().log(Status.PASS, result.getMethod().getMethodName() + " PASSED");
		} finally {
			ExtentReportManager.removeTest();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			ExtentReportManager.getTest().log(Status.FAIL, result.getMethod().getMethodName() + " FAILED");
			if (result.getThrowable() != null) {
				ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());
			}
		} finally {
			ExtentReportManager.removeTest();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		try {
			ExtentReportManager.getTest().log(Status.SKIP, result.getMethod().getMethodName() + " SKIPPED");
			if (result.getThrowable() != null) {
				ExtentReportManager.getTest().log(Status.SKIP, result.getThrowable());
			}
		} finally {
			ExtentReportManager.removeTest();
		}
	}

	@Override
	public void onFinish(ISuite suite) {
		ExtentReportManager.flush();
	}
}
