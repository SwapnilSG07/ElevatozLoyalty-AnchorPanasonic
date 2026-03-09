package com.assetz.pages.retailer;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ReferralPage {

	private AppiumDriver driver;
	private WebDriverWait wait;

	// Constructor

	public ReferralPage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[1]")
	private WebElement menuBtn;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Referral']")
	private WebElement referralBtn;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement referralTitle;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Enter Full Name']")
	private WebElement fullNameInput;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Enter Mobile Number']")
	private WebElement mobileNumberInput;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Enter Email Address']")
	private WebElement emailInput;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[4]")
	private WebElement projectDropdown;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='ZEN & SATO']")
	private WebElement selectValue;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text']")
	private WebElement submitBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Hi There, Thanks for sending in your referral! You'll receive a confirmation via email shortly.']")
	private WebElement messageText;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='OK']")
	private WebElement popupOkBtn;

	// Methods

	public void NavigateToReferral() {
		wait.until(ExpectedConditions.visibilityOf(menuBtn));
		menuBtn.click();
		wait.until(ExpectedConditions.visibilityOf(referralBtn));
		referralBtn.click();

	}

	public void FillFormToRefer() {
//		wait.until(ExpectedConditions.visibilityOf(referralTitle));
//
//		String actualMessage = referralTitle.getText().trim();

		fullNameInput.sendKeys("SwapnilTest");
		mobileNumberInput.sendKeys("7620898921");
		emailInput.sendKeys("swapnilelevatotest@gmail.com");
		projectDropdown.click();

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().text(\"ZEN & SATO\"))"));

		wait.until(ExpectedConditions.visibilityOf(selectValue));
		selectValue.click();

		wait.until(ExpectedConditions.visibilityOf(submitBtn));
		submitBtn.click();

//		return actualMessage;

	}

	public String getReferralSuccessMessage() {

		wait.until(ExpectedConditions.visibilityOf(messageText));
		String successMsg = messageText.getText().trim();

		popupOkBtn.click();

		return successMsg;
	}

}
