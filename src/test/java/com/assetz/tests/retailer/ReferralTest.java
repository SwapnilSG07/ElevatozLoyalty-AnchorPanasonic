package com.assetz.tests.retailer;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.ReferralPage;

public class ReferralTest extends BaseTest {

	private ReferralPage refer;

	@Test
	public void ReferralFlow() {
		loginAs("Retailer");

		refer = new ReferralPage(driver, wait);

		refer.NavigateToReferral();
		refer.FillFormToRefer();
		String actualMessage = refer.getReferralSuccessMessage();

		Assert.assertEquals(actualMessage,
				"Hi There, Thanks for sending in your referral! You'll receive a confirmation via email shortly.");

	}

}
