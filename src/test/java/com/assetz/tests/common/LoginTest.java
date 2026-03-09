package com.assetz.tests.common;

import com.assetz.base.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test()
    public void retailerLoginTest()   {
    	loginAs("retailer");
        // Add assertions for retailer landing page
    }
    
    @Test(enabled=false)
    public void programHeadLoginTest()   {
    	loginAs("programhead");
        // Add assertions for program head landing page
    }
}
