package com.assetz.pages.retailer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class QuizPage {

	private AppiumDriver driver;
	private WebDriverWait wait;

	public QuizPage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	// ---------- LOCATORS ----------

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[1]")
	private WebElement menuBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Quiz']")
	private WebElement quizBtn;

	@AndroidFindBy(xpath = "//android.view.View[@resource-id='appbar-content-title-text']")
	private WebElement quizTitle;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Participate']")
	private WebElement participateBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='What Does Luxury Mean to You?']")
	private WebElement question;

	// Methods

	public void clickOnMenu() {
		wait.until(ExpectedConditions.visibilityOf(menuBtn));
		wait.until(ExpectedConditions.elementToBeClickable(menuBtn));

		menuBtn.click();
	}

	public void ClickOnQuizModule() {
		wait.until(ExpectedConditions.visibilityOf(quizBtn));
		quizBtn.click();
	}

	public void ClickOnParticipateBtn() {
		wait.until(ExpectedConditions.visibilityOf(participateBtn));
		participateBtn.click();

	}

	public String getQuestionText() {

		wait.until(ExpectedConditions.visibilityOf(question));
		return question.getText();
	}
}
