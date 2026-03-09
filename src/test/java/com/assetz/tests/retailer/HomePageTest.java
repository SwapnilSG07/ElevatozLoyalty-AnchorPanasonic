package com.assetz.tests.retailer;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.CartPage;
import com.assetz.pages.retailer.RetailerHomePage;

public class HomePageTest extends BaseTest {

	@Test
	public void ProjectCheck() {

		loginAs("retailer"); // common login flow
		RetailerHomePage homepage = new RetailerHomePage(driver, wait);

		homepage.VerifyandClickMyHome();
		homepage.clickOnProject();

	}
}
