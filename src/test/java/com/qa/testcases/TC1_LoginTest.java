package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.SauceLoginPage;

public class TC1_LoginTest extends TestBase {
    SauceLoginPage loginPage;

    public TC1_LoginTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_sauce");
        loginPage = new SauceLoginPage();
    }

    @Test(priority = 1)
    public void loginTest() {

        System.out.println("Step 1: Logging in with standard_user...");
        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), " Login Failed: Did not redirect to inventory.");
        System.out.println("Login Successful.");
    }

    @Test(priority = 2)
    public void failedLoginTest() {

        System.out.println("Step 2: Testing locked_out_user...");

        driver.navigate().refresh();

        loginPage.login("locked_out_user", "secret_sauce");

        String error = loginPage.getErrorText();

        Assert.assertTrue(error.contains("Epic sadface"), " Assertion Failed: Error message incorrect.");
        System.out.println(" Negative Login Test Passed: Error detected -> " + error);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}