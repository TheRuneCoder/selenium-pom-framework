package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.QANavigationPage;

public class TC9_NavigationTest extends TestBase {
    QANavigationPage navPage;

    public TC9_NavigationTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_herokuapp");
        navPage = new QANavigationPage();
    }

    @Test
    public void navigationTest() throws InterruptedException {

        System.out.println("Step 1: Navigating to Hovers...");
        navPage.clickHoversLink();
        Thread.sleep(1000);
        Assert.assertTrue(navPage.isHoversPageDisplayed(), " Failed: Did not land on Hovers page.");

        System.out.println("Step 2: Hovering...");
        navPage.hoverOverFirstAvatar();
        Thread.sleep(1000);
        Assert.assertTrue(navPage.isUserNameVisible(), "Failed: Hidden text not visible.");
        Assert.assertEquals(navPage.getUserNameText(), "name: user1", " Failed: Text mismatch.");

        System.out.println("Step 3: Going Back...");
        driver.navigate().back();
        Thread.sleep(1000);
        Assert.assertFalse(driver.getCurrentUrl().contains("/hovers"), " Failed: Back button didn't work.");

        System.out.println(" TC9 Passed: Navigation successful.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}