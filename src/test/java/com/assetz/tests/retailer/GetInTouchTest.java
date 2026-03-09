package com.assetz.tests.retailer;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.assetz.base.BaseTest;
import com.assetz.pages.retailer.GetInTouchPage;

public class GetInTouchTest extends BaseTest {

	private GetInTouchPage touch;

	@BeforeMethod
	public void QueryFlow() {

		loginAs("retailer");

		touch = new GetInTouchPage(driver, wait);
		touch.navigateToGetTouch();

	}

	@Test(enabled = false)
	public void RaiseQueryMobile() {

		touch.CheckMobileRedirection();
	}

	@Test
	public void RaiseQueryInApp() {

		touch.raiseQuery();

	}

}
