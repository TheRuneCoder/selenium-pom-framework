package com.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.*;
import com.qa.base.TestBase;
import com.qa.pages.SauceLoginPage;

public class TC8_BoundaryTest extends TestBase {
    SauceLoginPage loginPage;

    public TC8_BoundaryTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization("url_sauce");
        loginPage = new SauceLoginPage();
    }

    @Test
    public void boundaryTest() {

        System.out.println("Step 1: Testing 0 Characters...");
        loginPage.login("", "");
        Assert.assertTrue(loginPage.getErrorText().contains("required"), " Failed: 0 char boundary not handled.");

        System.out.println("Step 2: Testing 500 Characters...");
        driver.navigate().refresh();

        String hugeString = new String(new char[500]).replace('\0', 'A');
        loginPage.login(hugeString, "secret_sauce");

        String error = loginPage.getErrorText();
        Assert.assertTrue(error.contains("do not match"), " Failed: System crashed on overflow input.");

        System.out.println("Boundary Tests Passed: System handled 0 and 500 characters gracefully.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}