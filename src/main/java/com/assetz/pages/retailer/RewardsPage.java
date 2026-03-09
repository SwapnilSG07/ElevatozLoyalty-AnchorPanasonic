package com.assetz.pages.retailer;

import java.time.Duration;
import java.util.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class RewardsPage {

	private AppiumDriver driver;
	private WebDriverWait wait;

	public RewardsPage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(20)), this);

	}

	// ---------- EXISTING LOCATORS ----------

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[1]")
	private WebElement menuBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Reward Catalogue']")
	private WebElement rewardsBtn;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement rewardsTitle;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Qstreet Casual Half Moon Circle And Triangle Earrings']")
	private WebElement selReward;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[6]")
	private WebElement qtyIncrease;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[5]")
	private WebElement qtyDecrease;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text and translate(@text,'0123456789','')='']")
	private WebElement qtyText;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Add to Cart']")
	private WebElement addToCartBtn2;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Item added successfully']")
	private WebElement successPopupText;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='OK']")
	private WebElement okPopup;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[2]")
	private WebElement openCartBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Remove']")
	private WebElement removeBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Cart is empty.']")
	private WebElement cartEmptyText;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Redeem']")
	private WebElement redeemBtn1;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='button-text'])[1]")
	private WebElement addToCartBtn1;

	@AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Insufficient balance points')]")
	private WebElement inssufficientBalanceText;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='OK']")
	private WebElement okBtnPopUp;

	@AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='Redeem']")
	private WebElement cartRedeemBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text' and @text='Confirm']")
	private WebElement redeemPopUpConfirmation;

	@AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='Confirm']")
	private WebElement finalConfirmationBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='button-text' and @text='Add items to Cart']")
	private WebElement rewardRedirection;

	// ===================================================
	// Methods
	// 1️⃣ Get All Rewards

	public void ClickOnMenuBtn() {

		wait.until(ExpectedConditions.visibilityOf(menuBtn));
		menuBtn.click();

	}

	public void ClickOnRewards() {
		wait.until(ExpectedConditions.visibilityOf(rewardsBtn));
		rewardsBtn.click();
	}

//	public String getRewardsTitle() {
//		wait.until(ExpectedConditions.visibilityOf(rewardsTitle));
//		return rewardsTitle.getText().trim();
//	}

	public void selectReward(String rewardName) {

		// Scroll until reward is visible
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().textContains(\"" + rewardName + "\"));"));

		// Create dynamic locator
		By rewardLocator = By.xpath("//android.widget.TextView[contains(@text,'" + rewardName + "')]");

		// Wait until clickable
		wait.until(ExpectedConditions.elementToBeClickable(rewardLocator));

		driver.findElement(rewardLocator).click();

		System.out.println("Reward Selected: " + rewardName);
	}

	public void AddToCartReward(String rewardName, int quantity) {

//		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
//				+ ".scrollIntoView(new UiSelector().textContains(\"Add to Cart\"));"));

		driver.findElement(AppiumBy
				.androidUIAutomator("new UiScrollable(new UiSelector())" + ".scrollIntoView(text(\"Add to Cart\"))"));

		wait.until(ExpectedConditions.visibilityOf(qtyText));

		int currentQty = Integer.parseInt(qtyText.getText().trim());

		while (currentQty < quantity) {
			qtyIncrease.click();
			wait.until(ExpectedConditions.visibilityOf(qtyText));
			currentQty = Integer.parseInt(qtyText.getText().trim());
		}

		while (currentQty > quantity) {
			qtyDecrease.click();
			wait.until(ExpectedConditions.visibilityOf(qtyText));
			currentQty = Integer.parseInt(qtyText.getText().trim());
		}

		System.out.println("Final Quantity: " + currentQty);

		wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn2));
		addToCartBtn2.click();

		System.out.println("Added to Cart Successfully");
	}

	public String validatePopUp() {

		wait.until(ExpectedConditions.visibilityOf(successPopupText));

		String popupMessage = successPopupText.getText().trim();

		okPopup.click();

		return popupMessage;
	}

	public void RemoveCartRewards() {
		wait.until(ExpectedConditions.visibilityOf(removeBtn));
		removeBtn.click();
	}

	public String VerifyCartEmpty() {
		wait.until(ExpectedConditions.visibilityOf(cartEmptyText));
		return cartEmptyText.getText();

	}

	public String clickRedeemAndValidatePopup(String rewardName, int quantity) {

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().textContains(\"" + rewardName + "\"));"));

		By rewardLocator = By.xpath("//android.widget.TextView[contains(@text,'" + rewardName + "')]");

		wait.until(ExpectedConditions.elementToBeClickable(rewardLocator));
		driver.findElement(rewardLocator).click();

		System.out.println("Reward Selected: " + rewardName);

		// Scroll to Add To Cart
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().description(\"Add to Cart\"));"));

		wait.until(ExpectedConditions.visibilityOf(addToCartBtn2));
		addToCartBtn2.click();

		wait.until(ExpectedConditions.visibilityOf(inssufficientBalanceText));

		String popupMessage = inssufficientBalanceText.getText().trim();
		okBtnPopUp.click();

		return popupMessage;
	}

	// Method for Test case 3--------------------------------------------------

	public void openCart() {
		wait.until(ExpectedConditions.visibilityOf(openCartBtn));
		openCartBtn.click();
	}

	public boolean isCartEmpty() {

		try {
			wait.until(ExpectedConditions.visibilityOf(cartEmptyText));
			return cartEmptyText.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void clearCartIfItemsExist() {

		if (!isCartEmpty()) {
			System.out.println("Cart has items. Removing them...");

			while (true) {
				try {
					wait.until(ExpectedConditions.visibilityOf(removeBtn));
					removeBtn.click();
				} catch (Exception e) {
					break; // No more remove button
				}
			}

			wait.until(ExpectedConditions.visibilityOf(cartEmptyText));
			System.out.println("Cart cleared successfully.");
		} else {
			System.out.println("Cart already empty.");
		}

	}

	public void clickAddItemsToCart() {
		wait.until(ExpectedConditions.visibilityOf(rewardRedirection));
		rewardRedirection.click();
	}

	public void RedeemRewardsFlow() {
		{

			driver.findElement(AppiumBy
					.androidUIAutomator("new UiScrollable(new UiSelector())" + ".scrollIntoView(text(\"Redeem\"))"));

			wait.until(ExpectedConditions.visibilityOf(redeemBtn1));

			redeemBtn1.click();

			wait.until(ExpectedConditions.visibilityOf(cartRedeemBtn));

			cartRedeemBtn.click();

			wait.until(ExpectedConditions.visibilityOf(redeemPopUpConfirmation));

			redeemPopUpConfirmation.click();

			wait.until(ExpectedConditions.visibilityOf(finalConfirmationBtn));

			finalConfirmationBtn.click();

		}
	}

	public void VerifyRedemptionReward() {
		
		

	}
}
