package com.assetz.pages.retailer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProfilePage {

	private AppiumDriver driver;
	private WebDriverWait wait;

	public ProfilePage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	// ---------- LOCATORS ----------

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Profile']")
	private WebElement profileBtn;

	@AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='button-container']")
	private WebElement editBtn;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement editPageTitle;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[3]")
	private WebElement emailField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text']")
	private WebElement verifyBtn;

	@AndroidFindBy(xpath = "//*[contains(@text,'verification link')]")
	private WebElement popText;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text' and @text='OK']")
	private WebElement okPopupBtn;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[4]")
	private WebElement DOBField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/date_picker_header_year']")
	private WebElement yearclick;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement selYear;

	@AndroidFindBy(xpath = "//android.view.View[@content-desc='30 January 2000']")
	private WebElement SelDate;

	@AndroidFindBy(id = "android:id/button1")
	private WebElement okBtn;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[5]")
	private WebElement Add1;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[6]")
	private WebElement Add2;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[7]")
	private WebElement Landmark;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[8]")
	private WebElement PinCode;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[5]")
	private WebElement City;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[6]")
	private WebElement State;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='󰄲']")
	private WebElement RedioBtnMarried;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='󰄱']")
	private WebElement RedioBtnUnMarried;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[6]")
	private WebElement spouseNameField;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[7]")
	private WebElement anniversaryField;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[8]")
	private WebElement spouseBirthDateField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Save Changes']")
	private WebElement saveBtn;

	// Methods

	public void ClickOnProfile() {

		wait.until(ExpectedConditions.visibilityOf(profileBtn));
		profileBtn.click();
		System.out.println("Profile btn clicked");

	}

	public boolean isEditButtonDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(editBtn));
		return editBtn.isDisplayed();
	}

	public void clickOnEditBtn() {
		wait.until(ExpectedConditions.elementToBeClickable(editBtn));
		editBtn.click();
	}

	public String getEditPageTitle() {

		wait.until(ExpectedConditions.visibilityOf(editPageTitle));
		return editPageTitle.getText();

	}

	public void EmailVerification() {

		emailField.sendKeys("swapnilelevatotest@gamil.com");
		verifyBtn.click();
	}

	public String closePopupAndGetMessage() {

		wait.until(ExpectedConditions.visibilityOf(popText));
		String message = popText.getText(); // Step 1: Get text

		wait.until(ExpectedConditions.elementToBeClickable(okPopupBtn));
		okPopupBtn.click(); // Step 3: Click OK

		wait.until(ExpectedConditions.invisibilityOf(popText)); // Ensure popup closed

		return message; // Return for verification
	}

	public void selectYear2000() {

		DOBField.click();

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().text(\"2000\"));"));

		driver.findElement(By.xpath("//android.view.View[@resource-id='appbar-content-title-text']")).click();
		SelDate.click();
		okBtn.click();

	}

	public void handleMaritalStatus(String status) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().text(\"Save Changes\"));"));
		if (status.equalsIgnoreCase("Married")) {

			wait.until(ExpectedConditions.elementToBeClickable(RedioBtnMarried));
			RedioBtnMarried.click();

			// Fill spouse details
			spouseNameField.sendKeys("Test Swapnil");

			anniversaryField.click();
			selectYear2000(); // or select date method

			spouseBirthDateField.click();
			selectYear2000();

			System.out.println("Married details filled");

		} else {

			wait.until(ExpectedConditions.elementToBeClickable(RedioBtnUnMarried));
			RedioBtnUnMarried.click();

			System.out.println("Unmarried selected – No extra fields required");
		}
	}

	public void ClickOnSaveChanges() {

		saveBtn.click();
	}
}
