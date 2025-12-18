package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.SauceCartPage;
import com.qa.pages.SauceInventoryPage;
import com.qa.pages.SauceLoginPage;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;

public class TC3_CartTest extends TestBase {
    SauceLoginPage loginPage;
    SauceInventoryPage inventoryPage;
    SauceCartPage cartPage;

    public TC3_CartTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_sauce");
        loginPage = new SauceLoginPage();
        inventoryPage = new SauceInventoryPage();
        cartPage = new SauceCartPage();

        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.localStorage.clear();");
        driver.navigate().refresh();
    }

    @Test
    public void cartTest() throws InterruptedException {

        System.out.println("Step 1: Adding 2 items to cart...");
        inventoryPage.addToCart(2);

        int badgeCount = inventoryPage.getCartCount();
        Assert.assertEquals(badgeCount, 2, "❌ Inventory Badge count mismatch.");

        System.out.println("Step 2: Going to Cart Page...");
        inventoryPage.clickCart();

        List<String> items = cartPage.getItemNames();
        System.out.println("Items in cart: " + items);
        Assert.assertEquals(items.size(), 2, "❌ Cart Page Mismatch: Expected 2 items.");

        System.out.println("Step 3: Removing the first item...");
        cartPage.removeItemByIndex(0);
        Thread.sleep(1000);

        int finalCount = cartPage.getCartItemCount();
        Assert.assertEquals(finalCount, 1, "❌ Removal Failed: Count did not drop to 1.");

        System.out.println("✅ TC3 Passed: Add, Verify, and Remove successful.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}