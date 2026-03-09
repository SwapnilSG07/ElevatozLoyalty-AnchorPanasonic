package com.assetz.listeners;

import com.assetz.base.DriverManager;
import com.assetz.utils.AppUtil;
import com.assetz.reports.ExtentManager;
import com.assetz.reports.ExtentTestManager;
import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

	private AppiumDriver driver;

	@Override
	public void onStart(ITestContext context) {
		System.out.println("=== Test Suite Started: " + context.getName() + " ===");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("=== Test Suite Finished: " + context.getName() + " ===");
		ExtentManager.getExtentReports().flush(); // generate report
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("=== Test Started: " + result.getName() + " ===");
		ExtentTestManager.startTest(result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("=== Test Passed: " + result.getName() + " ===");
		ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("=== Test Failed: " + result.getName() + " ===");

		// Get driver from BaseTest
		driver = DriverManager.getDriver();

		// Take screenshot on failure
		String screenshotName = result.getName() + ".png";
		AppUtil.takeScreenshot(driver, screenshotName);

		// Log in Extent report
		ExtentTestManager.getTest().log(Status.FAIL, "Test Failed: " + result.getThrowable());
		ExtentTestManager.getTest().addScreenCaptureFromPath("screenshots/" + screenshotName);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("=== Test Skipped: " + result.getName() + " ===");
		ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// not used
	}
}
