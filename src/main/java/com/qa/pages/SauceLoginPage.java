package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.base.TestBase;

public class SauceLoginPage extends TestBase {

    // --- LOGIN ELEMENTS ---
    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginBtn;

    // --- ERROR / VALIDATION ELEMENTS ---
    // The red error box that appears if you try to hack in
    @FindBy(css = "[data-test='error']")
    WebElement errorBox;

    public SauceLoginPage() {
        PageFactory.initElements(driver, this);
    }

    // --- ACTIONS ---

    public void login(String un, String pwd) {
        username.sendKeys(un);
        password.sendKeys(pwd);
        loginBtn.click();
    }

    // --- ASSERTIONS ---

    public boolean isLoginButtonDisplayed() {
        try {
            return loginBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorText() {
        try {
            return errorBox.getText();
        } catch (Exception e) {
            return "";
        }
    }
}