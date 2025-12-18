package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.AutomationSearchPage;

public class TC5_WishlistTest extends TestBase {
    AutomationSearchPage searchPage;

    public TC5_WishlistTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_automation");
        searchPage = new AutomationSearchPage();
    }

    @Test
    public void wishlistAndCompareTest() throws InterruptedException {

        System.out.println("Step 1: Searching for 'MacBook'...");
        searchPage.searchForItem("MacBook");
        Thread.sleep(1000);

        System.out.println("Step 2: Clicking 'Add to Wishlist'...");
        searchPage.clickFirstWishlist();
        Thread.sleep(1000);

        String alertText = searchPage.getAlertText();
        Assert.assertTrue(alertText.contains("must login") || alertText.contains("Success"),
                " Assertion Failed: Wishlist action did not trigger correct alert.");

        System.out.println(" Assertion Passed: Wishlist alert received: " + alertText);
        Thread.sleep(2000);

        System.out.println("Step 3: Adding 'MacBook' to Compare...");
        searchPage.clickFirstCompare();
        Thread.sleep(1000);

        Assert.assertTrue(searchPage.getAlertText().contains("Success"), " Failed to add first item to compare");

        System.out.println("Step 4: Searching for second item 'iPhone'...");
        searchPage.searchForItem("iPhone");
        Thread.sleep(1000);

        System.out.println("Step 5: Adding 'iPhone' to Compare...");
        searchPage.clickFirstCompare();
        Thread.sleep(1000);

        Assert.assertTrue(searchPage.getAlertText().contains("Success"), " Failed to add second item to compare");

        System.out.println("Step 6: Navigating to Comparison Page...");
        searchPage.goToComparePage();
        Thread.sleep(2000);

        Assert.assertTrue(searchPage.isCompareTableDisplayed(), " Assertion Failed: Comparison table not visible.");
        Assert.assertTrue(driver.getPageSource().contains("MacBook"), " MacBook missing from comparison");
        Assert.assertTrue(driver.getPageSource().contains("iPhone"), " iPhone missing from comparison");

        System.out.println(" Assertion Passed: Both products are visible in the comparison table.");
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}