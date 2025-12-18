package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.SauceLoginPage;

public class TC7_FormValidationTest extends TestBase {
    SauceLoginPage loginPage;

    public TC7_FormValidationTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_sauce");
        loginPage = new SauceLoginPage();
    }

    @Test
    public void formValidationTest() throws InterruptedException {

        System.out.println("Step 1: Clicking Login with empty fields...");
        driver.navigate().refresh();
        loginPage.login("", "");

        String error = loginPage.getErrorText();
        Assert.assertTrue(error.contains("Username is required"), " Failed: Empty username error missing.");
        System.out.println("Empty Username Validation Passed.");

        System.out.println("Step 2: Entering User but Empty Password...");
        driver.navigate().refresh();
        loginPage.login("standard_user", "");

        error = loginPage.getErrorText();
        Assert.assertTrue(error.contains("Password is required"), " Failed: Empty password error missing.");
        System.out.println(" Empty Password Validation Passed.");

        System.out.println("Step 3: Entering valid data...");
        driver.navigate().refresh();
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Failed: Valid login did not redirect.");
        System.out.println(" Valid Form Submission Passed.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}