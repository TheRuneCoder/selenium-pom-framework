package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.SauceCartPage;
import com.qa.pages.SauceCheckoutPage;
import com.qa.pages.SauceInventoryPage;
import com.qa.pages.SauceLoginPage;
import org.openqa.selenium.JavascriptExecutor;

public class TC6_CheckoutTest extends TestBase {
    SauceLoginPage loginPage;
    SauceInventoryPage inventoryPage;
    SauceCartPage cartPage;
    SauceCheckoutPage checkoutPage;

    public TC6_CheckoutTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_sauce");
        loginPage = new SauceLoginPage();
        inventoryPage = new SauceInventoryPage();
        cartPage = new SauceCartPage();
        checkoutPage = new SauceCheckoutPage();

        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.localStorage.clear();");
        driver.navigate().refresh();
    }

    @Test
    public void checkoutTest() throws InterruptedException {

        System.out.println("Step 1: Adding item...");
        inventoryPage.addToCart(1);
        inventoryPage.clickCart();

        System.out.println("Step 2: Starting Checkout...");
        cartPage.clickCheckout();

        System.out.println("Step 3: Entering Info...");
        checkoutPage.enterCheckoutDetails("John", "Doe", "12345");

        Thread.sleep(1000);

        checkoutPage.clickContinue();

        System.out.println("Step 4: Finishing...");

        checkoutPage.clickFinish();

        String message = checkoutPage.getSuccessMessage();
        Assert.assertTrue(message.contains("Thank you"), " Checkout Failed: Success message missing.");

        System.out.println(" TC6 Passed: Order Placed.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}