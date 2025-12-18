package com.qa.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.qa.base.TestBase;
import java.time.Duration;

public class QAFormPage extends TestBase {

    // --- LOGIN FORM ---
    @FindBy(id = "username")
    WebElement usernameInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    WebElement loginBtn;

    // --- SECURE AREA & MESSAGES ---
    @FindBy(id = "flash")
    WebElement alertBanner;

    @FindBy(xpath = "//h2[contains(text(),'Secure Area')]")
    WebElement secureHeader;

    // FIX: Using the exact class from your screenshot to be 100% sure
    @FindBy(css = ".button.secondary.radius")
    WebElement logoutBtn;

    public QAFormPage() {
        PageFactory.initElements(driver, this);
    }

    // --- ACTIONS ---
    public void fillForm(String user, String pass) {
        usernameInput.clear();
        usernameInput.sendKeys(user);
        passwordInput.clear();
        passwordInput.sendKeys(pass);
    }

    public void clickLogin() {
        loginBtn.click();
    }

    public void clickLogout() {
        try {
            // 1. Wait for it to be visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(logoutBtn));

            // 2. THE FIX: Use JavaScript to force the click
            // This ignores any overlapping elements or UI flakiness
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", logoutBtn);

        } catch (Exception e) {
            // Fallback to normal click if JS fails (rare)
            logoutBtn.click();
        }
    }

    // --- ASSERTIONS ---
    public String getAlertText() {
        try {
            return alertBanner.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLoginSuccessful() {
        try {
            return secureHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}