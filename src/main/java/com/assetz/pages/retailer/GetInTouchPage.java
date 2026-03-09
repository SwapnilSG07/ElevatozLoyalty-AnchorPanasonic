package com.assetz.pages.retailer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.assetz.utils.AppUtil;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class GetInTouchPage extends AppUtil {

	private AppiumDriver driver;

	private WebDriverWait wait;

	public GetInTouchPage(AppiumDriver driver, WebDriverWait wait) {

		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	// Methods--------------------------------------

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[1]")
	private WebElement menuBtn;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Get In Touch']")
	private WebElement getTouch;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement touchTitle;

	@AndroidFindBy(xpath = "(//android.widget.Button[@resource-id='icon-button'])[6]")
	private WebElement expandMb;

	@AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='Speak with Us : , +91-7290052444']/android.view.ViewGroup[1]")
	private WebElement mobileNumber;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='+91-7290052444']")
	private WebElement redirMobileNumber;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@text='󰬧'])[2]")
	private WebElement expandQuery;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='New Query']")
	private WebElement newQueryBtn;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined']")
	private WebElement unitNoClick;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='C-2125 - 63 DEGREE EAST (C & D) PHASE 1']")
	private WebElement selUnitDropValue;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Type of Query']")
	private WebElement queryTypeDropdown;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@text='Allotment Letter'])[1]")
	private WebElement selQuery;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Sub Reason']")
	private WebElement reason;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Others']")
	private WebElement selReason;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id='text-input-outlined'])[4]")
	private WebElement description;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined' and @text='Priority']")
	private WebElement priority;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Medium']")
	private WebElement selPriority;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Submit']")
	private WebElement submitBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Your Query has been Raised Successfully')]")
	private WebElement message;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='button-container'])[2]")
	private WebElement popUpOkBtn;

	// History locators---------------

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='History']")
	private WebElement historyBtn;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='text-input-outlined']")
	private WebElement historyUnitNo;

	// Will use the unit no selection same above locators already find

	// Methods-------------------------------------------------------------------------------

	public void navigateToGetTouch() {

		wait.until(ExpectedConditions.elementToBeClickable(menuBtn)).click();

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().description(\"Get In Touch\"));"));

		wait.until(ExpectedConditions.elementToBeClickable(getTouch)).click();
	}

	public void CheckMobileRedirection() {

		expandMb.click();
		wait.until(ExpectedConditions.visibilityOf(mobileNumber));

		mobileNumber.isDisplayed();
		redirMobileNumber.click();

	}

	public void raiseQuery() {

		expandQuery.click();
		wait.until(ExpectedConditions.visibilityOf(newQueryBtn));

		newQueryBtn.click();
		wait.until(ExpectedConditions.visibilityOf(unitNoClick));

		unitNoClick.click();
		selUnitDropValue.click();

		queryTypeDropdown.click();

		wait.until(ExpectedConditions.visibilityOf(selQuery));
		selQuery.click();

		reason.click();
		wait.until(ExpectedConditions.visibilityOf(selReason));

		selReason.click();

		description.sendKeys("For Testing purpose i am creating the ticket");
		priority.click();
		wait.until(ExpectedConditions.visibilityOf(selPriority));

		selPriority.click();

		submitBtn.click();

	}

	public String getQueryNumber() {

		String fullMessage = message.getText();

		// Extract query number after "is"
		String queryNumber = fullMessage.substring(fullMessage.lastIndexOf("is") + 2).trim();

		System.out.println("Generated Query Number: " + queryNumber);

		popUpOkBtn.click();

		return queryNumber;
	}

}
