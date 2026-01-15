package com.TestCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pages.LandingPage;

public class LandingPageTestCase extends BaseClass {

    LandingPage lp;

    @BeforeMethod
    public void setup() {
        lp = new LandingPage(driver);
    }

    @Test
    public void testEmailDisplayed() {
        Assert.assertTrue(lp.isEmailDisplayed());
    }

    @Test
    public void testRegisterDisplayed() {
        Assert.assertTrue(lp.isRegisterDisplayed());
    }

    @Test
    public void testAdvanceSearchDisplayed() {
        Assert.assertTrue(lp.isAdvanceSearchDisplayed());
    }

    @Test
    public void testEmailClickable() {
        lp.isEmailClickable();
        Assert.assertEquals(
            driver.getCurrentUrl(),
            "https://javabykiran.in/other/cc/login"
        );
    }

    @Test
    public void testRegisterClickable() {
        lp.isRegisterClickable();
        Assert.assertEquals(
            driver.getCurrentUrl(),
            "https://javabykiran.in/other/cc/Register"
        );
    }

    @Test
    public void testAdvanceSearchClickable() {
        lp.isAdvanceSearchClickable();
        Assert.assertEquals(
            driver.getCurrentUrl(),
            "https://javabykiran.in/other/cc/search"
        );
    }

    @Test
    public void testInSearchBox() {
        lp.searchBox("rstrst");
        Assert.assertEquals(lp.NoProduct(),"No products found.");
    }
}
