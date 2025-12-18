package com.qa.testcases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.SauceInventoryPage;
import com.qa.pages.SauceLoginPage;

public class TC2_SortingTest extends TestBase {
    SauceInventoryPage inventoryPage;
    SauceLoginPage loginPage;

    public TC2_SortingTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_sauce");
        loginPage = new SauceLoginPage();
        inventoryPage = new SauceInventoryPage();
        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
    }

    @Test
    public void sortTest() throws InterruptedException {

        inventoryPage.selectSort("lohi");

        List<Double> prices = inventoryPage.getPriceList();
        List<Double> sortedPrices = new ArrayList<>(prices);
        Collections.sort(sortedPrices);
        Assert.assertEquals(prices, sortedPrices, "Price sorting failed!");

        System.out.println(" Price Low-to-High verified. Pausing...");
        Thread.sleep(3000);

        inventoryPage.selectSort("za");

        System.out.println(" Name Z-to-A selected. Pausing...");
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}