package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.QAFormPage;

public class TC10_SessionTest extends TestBase {
    QAFormPage formPage;

    public TC10_SessionTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_herokuapp_login");
        formPage = new QAFormPage();
    }

    @Test
    public void sessionTest() throws InterruptedException {
        // ---------------------------------------------------------------
        // SCENARIO 1: LOGIN
        // ---------------------------------------------------------------
        System.out.println("Step 1: Logging in...");
        formPage.fillForm("tomsmith", "SuperSecretPassword!");
        formPage.clickLogin();
        Thread.sleep(1000);

        Assert.assertTrue(formPage.isLoginSuccessful(), " Failed: Login not successful.");
        System.out.println(" Session Created.");

        // ---------------------------------------------------------------
        // SCENARIO 2: LOGOUT (With Verification)
        // ---------------------------------------------------------------
        System.out.println("Step 2: Logging out...");
        formPage.clickLogout();
        Thread.sleep(2000); // Allow time for redirect

        // CRITICAL CHECK: Did the logout button actually work?
        String postLogoutUrl = driver.getCurrentUrl();
        Assert.assertTrue(postLogoutUrl.contains("/login"),
                " FATAL ERROR: Logout click didn't work! Still on URL: " + postLogoutUrl);

        System.out.println(" Logout Successful (Verified URL).");

        // ---------------------------------------------------------------
        // SCENARIO 3: SECURITY CHECK
        // ---------------------------------------------------------------
        System.out.println("Step 3: Attempting illegal access to Secure Area...");

        // 1. Try to go to the secure URL
        driver.navigate().to("https://the-internet.herokuapp.com/secure");
        Thread.sleep(1000);

        // 2. Refresh to clear any cache
        driver.navigate().refresh();
        Thread.sleep(1000);

        // 3. Verify we are kicked back to login
        String finalUrl = driver.getCurrentUrl();
        Assert.assertTrue(finalUrl.contains("/login"),
                " SECURITY FAIL: Browser stayed on Secure Area! URL: " + finalUrl);

        // 4. Verify message
        // Assert.assertTrue(formPage.getAlertText().contains("login"),
        // " Failed: 'Must login' error not displayed.");

        System.out.println(" TC10 Passed: Session lifecycle secure.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}