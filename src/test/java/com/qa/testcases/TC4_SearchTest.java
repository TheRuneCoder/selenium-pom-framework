package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.AutomationSearchPage;

public class TC4_SearchTest extends TestBase {
    AutomationSearchPage searchPage;

    public TC4_SearchTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_automation");
        searchPage = new AutomationSearchPage();
    }

    @Test
    public void searchTest() throws InterruptedException {

        System.out.println("Step 1: Searching for valid item 'MacBook'...");
        searchPage.searchForItem("MacBook");
        Thread.sleep(2000);

        boolean hasItems = searchPage.doResultsContain("MacBook");
        Assert.assertTrue(hasItems, " Assertion Failed: No products found with name 'MacBook'");
        System.out.println(" Assertion Passed: Results contain 'MacBook'.");

        System.out.println("Step 2: Searching for invalid item 'asdfxyz'...");
        searchPage.searchForItem("asdfxyz");
        Thread.sleep(2000);

        boolean isMsgShown = searchPage.isNoResultMsgDisplayed();
        Assert.assertTrue(isMsgShown, " Assertion Failed: 'No results' message not displayed.");

        System.out.println(" Assertion Passed: 'No results' message is visible.");
        Thread.sleep(2000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}