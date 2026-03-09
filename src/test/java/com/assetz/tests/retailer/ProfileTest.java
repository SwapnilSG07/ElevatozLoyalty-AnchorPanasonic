package com.assetz.tests.retailer;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.ProfilePage;

public class ProfileTest extends BaseTest {

	@Test
	public void EditProfile() {

		loginAs("retailer"); // common login flow

		ProfilePage profile = new ProfilePage(driver, wait);
		profile.ClickOnProfile();

		// Verify Edit button
//		Assert.assertTrue(profile.isEditButtonDisplayed(), "Edit button not visible");

		// Click Edit
		profile.clickOnEditBtn();

//		String actualTitle = profile.getEditPageTitle();
//		String expectedTitle = "Edit Profile";
//
//		Assert.assertEquals(actualTitle, expectedTitle, "Edit page title is not matching");

		profile.EmailVerification();
		System.out.println("Email Verified");
		profile.closePopupAndGetMessage();
		String actualMessage = profile.closePopupAndGetMessage();
		Assert.assertEquals(actualMessage, "Verification email sent successfully", "Popup message mismatch");
		System.out.println("Pop-up Done");
		profile.selectYear2000();
		System.out.println("Date Selected");
		profile.handleMaritalStatus("Unmarried");
		System.out.println("Marrital Status Done");
		profile.ClickOnSaveChanges();
		System.out.println("Save Changes Done");


	}

}
