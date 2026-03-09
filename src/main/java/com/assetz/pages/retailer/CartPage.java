package com.assetz.pages.retailer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.assetz.utils.AppUtil;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AppUtil {

	private AppiumDriver driver;
	private WebDriverWait wait;

	public CartPage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	// ---------- LOCATORS ----------

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[2]")
	private WebElement cartBtn;

	@AndroidFindBy(id = "appbar-content")
	private WebElement cartPageTitle;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text' and @text='Change or Add Address']")
	private WebElement addBtn;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Add Address']")
	private WebElement addAddressbtn;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[1]")
	private WebElement add1;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[2]")
	private WebElement add2;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[3]")
	private WebElement Landmark;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[4]")
	private WebElement pinCode;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[5]")
	private WebElement city;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[6]")
	private WebElement state;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Test Customer']")
	private WebElement testName;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='9191919191']")
	private WebElement mobileNumber;

	@AndroidFindBy(xpath = "(//android.widget.RadioButton)[1]")
	private WebElement addTypeRadioBtn;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Save']")
	private WebElement saveBtn;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@text=''])[1]")
	private WebElement textEdit;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Update']")
	private WebElement updateBtn;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='button-container'])[2]")
	private WebElement updateBtnText;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text' and @text='Add items to Cart']")
	private WebElement rewardRedirection;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement rewardTitle;

	// ---------- ACTION METHODS ----------

	public void clickOnCartButton() {
		wait.until(ExpectedConditions.elementToBeClickable(cartBtn));
		cartBtn.click();
	}

	public String getCartPageTitle() {

		// Wait until title element is visible
		wait.until(ExpectedConditions.visibilityOf(cartPageTitle));

		// Wait until text is actually loaded
		wait.until(driver -> !cartPageTitle.getAttribute("text").trim().isEmpty());

		String title = cartPageTitle.getAttribute("text");

		// Print title in console
		System.out.println("Cart Page Title: " + title);

		return title;
	}

	public void clickChangeOrAddAddress() {
		wait.until(ExpectedConditions.elementToBeClickable(addBtn));
		addBtn.click();
	}

	// ---------- GETTER METHODS (for assertions) ----------

	public boolean isAddAddressButtonVisible() {
		wait.until(ExpectedConditions.visibilityOf(addAddressbtn));
		return addAddressbtn.isDisplayed();
	}

	public void ClickAddressBtn() {

		addAddressbtn.click();

	}

	public void AddForm() {

		add1.sendKeys("Pawar");
		add2.sendKeys("Pawar");
		Landmark.sendKeys("Baramati");
		pinCode.sendKeys("413133");

	}

	public String getCityValue() {
		wait.until(ExpectedConditions.visibilityOf(city));
		return city.getText();

	}

	public String getStateValue() {
		wait.until(ExpectedConditions.visibilityOf(state));
		return state.getText();
	}

	public boolean verifyNameFieldReadOnlyWithValue(String expectedValue) {

		wait.until(ExpectedConditions.visibilityOf(testName));

		String actualValue = testName.getText();
		boolean isEditable = testName.isEnabled();

		return actualValue.equals(expectedValue) && !isEditable;
	}

	public boolean verifyMobileFieldReadOnlyWithValue(String expectedValue) {

		wait.until(ExpectedConditions.visibilityOf(mobileNumber));

		String actualValue = mobileNumber.getText();
		boolean isEditable = mobileNumber.isEnabled();

		return actualValue.equals(expectedValue) && !isEditable;
	}

	public void selectAddTypeRadioButton() {

		wait.until(ExpectedConditions.elementToBeClickable(addTypeRadioBtn));

		if (!addTypeRadioBtn.isSelected()) {
			addTypeRadioBtn.click();
		}

		System.out.println("Radio button selected");

	}

	public void scrollToSaveAndClick() {

		driver.findElement(
				AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector())" + ".scrollIntoView(text(\"Save\"))"));

		wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
		saveBtn.click();
	}

	public void clickOnEdit() {

		wait.until(ExpectedConditions.elementToBeClickable(textEdit));
		textEdit.click();
	}

	public void EditField() {

		wait.until(ExpectedConditions.visibilityOf(pinCode));

		pinCode.click();
		pinCode.clear(); // VERY IMPORTANT
		pinCode.sendKeys("411041");

		System.out.println("Pincode updated");
	}

	public void ScrollToUpdateBtn() {

		driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector())" + ".scrollIntoView(text(\"Update\"))"));

	}

	public void ClickOnUpdateBtn() {

		wait.until(ExpectedConditions.elementToBeClickable(updateBtnText));
		updateBtn.click();
		updateBtnText.click();
	}

	public void CheckRedirection() {
		wait.until(ExpectedConditions.visibilityOf(rewardRedirection));
		rewardRedirection.click();

	}

	public String getRewardTitle() {
		wait.until(ExpectedConditions.visibilityOf(rewardTitle));

		String actualTitle = rewardTitle.getText();
		System.out.println("Reward Title: " + actualTitle);
		return actualTitle;
	}
}
