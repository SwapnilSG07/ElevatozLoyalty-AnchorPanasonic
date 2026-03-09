package com.assetz.tests.retailer;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.EarnHistoryPage;

public class EarnHistoryTest extends BaseTest {

	@Test
	public void verifyFromDateSelection() throws InterruptedException {

		// Step 1: Login as retailer
		loginAs("retailer");

		// Step 2: Initialize the Earn History Page
		EarnHistoryPage history = new EarnHistoryPage(driver, wait);

		// Step 3: Navigate to Earn History screen
		history.navigationToEarnHistory();

		// Step 4: Click on From Date field to open calendar
		history.clickOnFromDate();
		System.out.println("Calendar Opened");

		// Step 5: Define target date
		String day = "4";
		String month = "May";
		String year = "2024";

		// Step 6: Select the date (Year → Month → Day)
		history.selectDate(day, month, year);

		// Step 7: Get selected date from the field
		String actualDate = history.getSelectedFromDate();
		System.out.println("Selected Date: " + actualDate);

		// Step 8: Validate that the date has been selected correctly
		Assert.assertTrue(actualDate.contains(day), "Selected day is not displayed correctly!");
		Assert.assertTrue(actualDate.toLowerCase().contains(month.toLowerCase()),
				"Selected month is not displayed correctly!");
		Assert.assertTrue(actualDate.contains(year), "Selected year is not displayed correctly!");
	}
}