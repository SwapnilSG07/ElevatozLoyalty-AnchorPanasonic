package com.assetz.tests.retailer;

import static org.testng.Assert.assertEquals;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.CartPage;
import com.assetz.pages.retailer.RewardsPage;

public class RewardsTest extends BaseTest {

	private RewardsPage rewardsPage;

	@BeforeMethod
	public void loginBeforeEachTest() {

		loginAs("retailer"); // common login flow

		rewardsPage = new RewardsPage(driver, wait);

	}

	@Test(enabled = false)
	public void SelectRewardsandAddToCard() {

		rewardsPage.ClickOnMenuBtn();
		rewardsPage.ClickOnRewards();

		// String actualTitle = rewardsPage.getRewardsTitle();
		// Assert.assertEquals(actualTitle, "Rewards", "Rewards title mismatch!");
		// System.out.println("Rewards Title Verified Successfully");
		String rewardName = "Half Moon Circle";
		rewardsPage.selectReward(rewardName);
		// Step 4: Set Quantity & Add To Cart
		int quantity = 1;
		rewardsPage.AddToCartReward(rewardName, quantity);

		// Step 5: Validate Success Popup
		String actualPopupMessage = rewardsPage.validatePopUp();

		Assert.assertEquals(actualPopupMessage, "Item added successfully",
				"Popup message mismatch! Actual message: " + actualPopupMessage);

		System.out.println("Reward Added Successfully With Quantity: " + quantity);
		rewardsPage.RemoveCartRewards();
		rewardsPage.VerifyCartEmpty();

	}

	@Test(enabled = false)
	public void InsufficientPointsError() {

		rewardsPage.ClickOnMenuBtn();
		rewardsPage.ClickOnRewards();

		String rewardName = "Kalyan Diamond E-Gift Card worth Rs 25000";
		int quantity = 1;

		String actualPopupMessage = rewardsPage.clickRedeemAndValidatePopup(rewardName, quantity);

		System.out.println("Popup Message: " + actualPopupMessage);

		Assert.assertTrue(
				actualPopupMessage
						.matches("Insufficient balance points to add to cart\\. You have only \\d+ points\\.?"),
				"Popup message structure is incorrect!");
	}

	@Test
	public void RedeemRewardFlow() {

		rewardsPage.openCart();
		rewardsPage.isCartEmpty();
		rewardsPage.clearCartIfItemsExist();
		rewardsPage.clickAddItemsToCart();

		String rewardName = "Half Moon Circle";
		int quantity = 1;

		rewardsPage.selectReward(rewardName);
		rewardsPage.RedeemRewardsFlow();
	}

}