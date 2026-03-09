package com.assetz.pages.common;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {

	private AppiumDriver driver;
	private WebDriverWait wait;

	// ---------- DYNAMIC LOCATORS ----------
	private By otpInputLocator = By
			.xpath("//android.view.ViewGroup[@resource-id='card-container']//android.widget.EditText");

	private By submitBtnLocator = By.xpath("//android.widget.TextView[@resource-id='button-text']");

	// ---------- CONSTRUCTOR ----------
	public LoginPage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	// ---------- STATIC PAGE ELEMENTS ----------
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined']")
	private WebElement mobileNumberInput;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Request OTP']")
	private WebElement reqOtpButtonEnabled;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement dashboardTitle;

	// ---------------- METHODS ----------------

	public void enterMobileNumber(String mobileNumber) {

		wait.until(ExpectedConditions.visibilityOf(mobileNumberInput));
		wait.until(ExpectedConditions.elementToBeClickable(mobileNumberInput));

		mobileNumberInput.clear();
		mobileNumberInput.sendKeys(mobileNumber);
	}

	public void clickReqOtpButton() {

		wait.until(ExpectedConditions.elementToBeClickable(reqOtpButtonEnabled));
		reqOtpButtonEnabled.click();

		// Wait until OTP inputs appear (freshly rendered)
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(otpInputLocator, 0));

		System.out.println("OTP screen fully loaded");
	}

	public void enterOtp(String otp) {

		if (otp.length() != 6) {
			throw new IllegalArgumentException("OTP must be exactly 6 digits");
		}

		// 🔥 WAIT UNTIL ALL 6 OTP FIELDS APPEAR
		wait.until(driver -> driver.findElements(otpInputLocator).size() == 6);

		for (int i = 0; i < otp.length(); i++) {

			// fetch fresh fields every time (avoid stale)
			List<WebElement> otpFields = driver.findElements(otpInputLocator);

			otpFields.get(i).clear();
			otpFields.get(i).sendKeys(String.valueOf(otp.charAt(i)));
		}

		wait.until(ExpectedConditions.elementToBeClickable(submitBtnLocator));
	}

	public void clickSubmitButton() {

		WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitBtnLocator));

		submit.click();

		// Wait for dashboard to load
		wait.until(ExpectedConditions.visibilityOf(dashboardTitle));
	}

	public void verifyDashboardTitle(String expectedTitle) {
		wait.until(ExpectedConditions.visibilityOf(dashboardTitle));

		String actualTitle = dashboardTitle.getText();
		Assert.assertEquals(actualTitle, expectedTitle, "Dashboard title mismatch");

		System.out.println("Title Verified Successfully");
	}
}
