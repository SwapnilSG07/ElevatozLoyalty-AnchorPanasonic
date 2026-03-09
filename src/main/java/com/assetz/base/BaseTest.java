package com.assetz.base;

import com.assetz.pages.common.LoginPage;
import com.assetz.utils.AppUtil;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

	protected AppiumDriver driver;
	protected WebDriverWait wait;

	@BeforeMethod(alwaysRun = true)
	public void setUp() {

		DriverManager.initDriver();
		driver = DriverManager.getDriver();

		// Common wait for all tests
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {

		System.out.println("Closing driver...");
		DriverManager.quitDriver();
	}

	protected void loginAs(String userRole)  {

		AppUtil.loadUser(userRole);

		String mobile = AppUtil.getUserProperty("mobile.number");
		String otp = AppUtil.getUserProperty("otp");

		LoginPage loginPage = new LoginPage(driver, wait);

		loginPage.enterMobileNumber(mobile);

		loginPage.clickReqOtpButton();
		loginPage.enterOtp(otp);
		loginPage.clickSubmitButton();
		loginPage.verifyDashboardTitle("Dashboard");
	}
}
