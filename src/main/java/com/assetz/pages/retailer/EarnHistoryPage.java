package com.assetz.pages.retailer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.assetz.utils.AppUtil;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class EarnHistoryPage extends AppUtil {

	private AppiumDriver driver;
	private WebDriverWait wait;

	public EarnHistoryPage(AppiumDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

	// ================= Locators ==================
	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='icon-button-container'])[1]")
	private WebElement menuBtn;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Earn History']")
	private WebElement earnHistoryBtn;

	@AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='text-input-outline'])[1]")
	private WebElement fromDate;

	@AndroidFindBy(id = "android:id/date_picker_header_year")
	private WebElement yearHeader;

	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Previous month']")
	private WebElement preMonthBtn;

	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Next month']")
	private WebElement nextMonthBtn;

	@AndroidFindBy(id = "android:id/button1")
	private WebElement okButton;

	// ================= Methods ==================

	public void navigationToEarnHistory() {
		wait.until(ExpectedConditions.elementToBeClickable(menuBtn)).click();
		wait.until(ExpectedConditions.elementToBeClickable(earnHistoryBtn)).click();
	}

	public void clickOnFromDate() {
		wait.until(ExpectedConditions.elementToBeClickable(fromDate)).click();
	}

	// Scrollable Year selection
	public void selectYear(String year) {
		wait.until(ExpectedConditions.visibilityOf(yearHeader)).click();
		driver.findElement(
				AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
						+ "new UiSelector().text(\"" + year + "\"))"))
				.click();
		System.out.println("Selected Year: " + year);
	}

	// Navigate months until the target month/year is visible
	public void selectMonth(String targetMonth, String targetYear) {
		int targetMonthNumber = getMonthNumber(targetMonth);
		int targetYearNumber = Integer.parseInt(targetYear);

		for (int i = 0; i < 24; i++) { // limit to 24 to avoid infinite loops
			WebElement monthYearHeader;
			String headerText = "";

			try {
				// Try common calendar header locators, adjust if needed
				monthYearHeader = driver.findElement(By.id("android:id/date_picker_header_date"));
				headerText = monthYearHeader.getAttribute("content-desc");
			} catch (Exception e1) {
				try {
					monthYearHeader = driver.findElement(By.id("android:id/date_picker_header"));
					headerText = monthYearHeader.getText();
				} catch (Exception e2) {
					System.out.println("Could not find calendar header element, retrying...");
				}
			}

			System.out.println("Calendar header text: '" + headerText + "'");

			if (headerText == null || headerText.isEmpty()) {
				System.out.println("Header text empty, clicking next month");
				wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();
				continue;
			}

			// Example headerText: "Sun, Jan 28" or "January 2024"
			// Extract month and year robustly:
			String monthText = "";
			int yearText = 0;

			// Use regex pattern to extract month and year from header text
			java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("([A-Za-z]+)\\s+\\d{0,2},?\\s*(\\d{4})");
			java.util.regex.Matcher matcher = pattern.matcher(headerText);

			if (matcher.find()) {
				monthText = matcher.group(1);
				yearText = Integer.parseInt(matcher.group(2));
			} else {
				// fallback parse: split by space and check parts
				String[] parts = headerText.split(" ");
				if (parts.length >= 2) {
					monthText = parts[0];
					try {
						yearText = Integer.parseInt(parts[parts.length - 1].replaceAll("[^0-9]", ""));
					} catch (NumberFormatException nfe) {
						System.out.println("Failed to parse year, clicking next month");
						wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();
						continue;
					}
				} else {
					System.out.println("Header text format unexpected, clicking next month");
					wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();
					continue;
				}
			}

			int currentMonth = getMonthNumber(monthText);

			System.out.println("Current calendar month/year: " + monthText + " / " + yearText);
			if (currentMonth == targetMonthNumber && yearText == targetYearNumber) {
				System.out.println("Target month/year reached");
				break;
			} else if (yearText > targetYearNumber
					|| (yearText == targetYearNumber && currentMonth > targetMonthNumber)) {
				System.out.println("Clicking previous month");
				wait.until(ExpectedConditions.elementToBeClickable(preMonthBtn)).click();
			} else {
				System.out.println("Clicking next month");
				wait.until(ExpectedConditions.elementToBeClickable(nextMonthBtn)).click();
			}
		}
	}

	// Map month name to number
	private int getMonthNumber(String month) {
		switch (month.toLowerCase()) {
		case "jan":
		case "january":
			return 1;
		case "feb":
		case "february":
			return 2;
		case "mar":
		case "march":
			return 3;
		case "apr":
		case "april":
			return 4;
		case "may":
			return 5;
		case "jun":
		case "june":
			return 6;
		case "jul":
		case "july":
			return 7;
		case "aug":
		case "august":
			return 8;
		case "sep":
		case "september":
			return 9;
		case "oct":
		case "october":
			return 10;
		case "nov":
		case "november":
			return 11;
		case "dec":
		case "december":
			return 12;
		default:
			return 0;
		}
	}

	// Select day by visible text
	public void selectDay(String day) {
		String xpath = "//android.view.View[@text='" + day + "']";
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
		System.out.println("Selected day: " + day);
	}

	// Full date selection method
	public void selectDate(String day, String month, String year) {
		selectYear(year);
		selectMonth(month, year);
		selectDay(day);
		wait.until(ExpectedConditions.elementToBeClickable(okButton)).click();
		System.out.println("Clicked OK button");
	}

	public String getSelectedFromDate() {
		wait.until(ExpectedConditions.visibilityOf(fromDate));
		String selectedDate = fromDate.getAttribute("text").trim();
		System.out.println("Selected date from field: " + selectedDate);
		return selectedDate;
	}
}