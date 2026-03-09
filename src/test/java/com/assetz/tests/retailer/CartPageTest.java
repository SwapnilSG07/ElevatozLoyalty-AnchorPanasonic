package com.assetz.tests.retailer;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.CartPage;

import io.appium.java_client.AppiumBy;

public class CartPageTest extends BaseTest {

	private CartPage cartPage;

	// 🔥 COMMON LOGIN FOR ALL TEST METHODS

	@BeforeMethod
	public void loginBeforeEachTest() {

		loginAs("retailer"); // common login flow
		cartPage = new CartPage(driver, wait);

		// Step 2: Cart page actions
		cartPage = new CartPage(driver, wait);

		cartPage.clickOnCartButton();
		System.out.println("Redirected to cart page");
	}

	@Test(enabled = false)
	public void verifyAddAddressCartFlow() {

		// Get and print title
//		String actualTitle = cartPage.getCartPageTitle();
//
//		// Assertion
//		Assert.assertEquals(actualTitle, "Cart", "Cart page title mismatch");
		cartPage.clickChangeOrAddAddress();

		Assert.assertTrue(cartPage.isAddAddressButtonVisible(), "Add Address button not visible");

		System.out.println("Navigated to the next page to add the address ");

		cartPage.ClickAddressBtn();

		System.out.println("Cart flow executed successfully");

		// ---------- STEP 3: Fill Address Form ----------

		cartPage.AddForm();

		// ---------- STEP 4: Validate Auto-filled City & State ----------

		Assert.assertEquals(cartPage.getCityValue(), "Baramati", "City value mismatch");

		Assert.assertEquals(cartPage.getStateValue(), "Maharashtra", "State value mismatch");

		// ---------- STEP 5: Validate Read-only Fields ----------

		Assert.assertTrue(cartPage.verifyNameFieldReadOnlyWithValue("Test Customer"),
				"Name field should be readonly or value incorrect");

		Assert.assertTrue(cartPage.verifyMobileFieldReadOnlyWithValue("9191919191"),
				"Mobile field should be readonly or value incorrect");

		// ---------- STEP 6: Select Address Type ----------

		cartPage.selectAddTypeRadioButton();

		// ---------- STEP 7: Save ----------

		cartPage.scrollToSaveAndClick();

		System.out.println("Address flow completed successfully");
	}

	@Test
	public void verifyEditAddressCartFlow() {

		cartPage.clickChangeOrAddAddress();

		cartPage.clickOnEdit();

		cartPage.EditField();
		cartPage.ScrollToUpdateBtn();

		cartPage.ClickOnUpdateBtn();

		cartPage.CheckRedirection();

		String actualTitle = cartPage.getRewardTitle();

		Assert.assertEquals(actualTitle, "Rewards", "Title does not match!");

	}

	public void DeleteAddress() {

		cartPage.clickChangeOrAddAddress();
		cartPage.clickOnEdit();

	}
}
