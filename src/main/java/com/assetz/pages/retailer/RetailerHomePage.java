package com.assetz.pages.retailer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class RetailerHomePage {

	private AppiumDriver driver;
	private WebDriverWait wait;

	// ✅ Matching constructor
	public RetailerHomePage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	// Locators
	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='My Home']")
	private WebElement myHomeBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='63 DEGREE EAST (C & D) PHASE 1']")
	private WebElement projectTab;

	// Methods

	public void VerifyandClickMyHome() {
		wait.until(ExpectedConditions.visibilityOf(myHomeBtn));
		myHomeBtn.click();

	}

	public void clickOnProject() {
		wait.until(ExpectedConditions.visibilityOf(projectTab));
		projectTab.click();
	}
}
