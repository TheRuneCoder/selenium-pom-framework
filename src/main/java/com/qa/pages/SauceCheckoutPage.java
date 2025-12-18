package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.qa.base.TestBase;
import java.time.Duration;

public class SauceCheckoutPage extends TestBase {

    // --- CHECKOUT: YOUR INFORMATION ---
    @FindBy(id = "first-name")
    WebElement firstNameInput;

    @FindBy(id = "last-name")
    WebElement lastNameInput;

    @FindBy(id = "postal-code")
    WebElement zipInput;

    @FindBy(id = "continue")
    WebElement continueBtn;

    // --- CHECKOUT: OVERVIEW ---
    @FindBy(id = "finish")
    WebElement finishBtn;

    // --- CHECKOUT: COMPLETE ---
    @FindBy(className = "complete-header")
    WebElement successHeader;

    public SauceCheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    // --- ACTIONS ---

    public void enterCheckoutDetails(String fName, String lName, String zip) {
        // FIX: Wait for the First Name field to be visible before typing
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(firstNameInput));

        // Clear fields first (good practice) and then type
        firstNameInput.clear();
        firstNameInput.sendKeys(fName);

        lastNameInput.clear();
        lastNameInput.sendKeys(lName);

        zipInput.clear();
        zipInput.sendKeys(zip);
    }

    public void clickContinue() {
        continueBtn.click();
    }

    public void clickFinish() {
        // FIX: Wait for the Finish button to appear (meaning we moved to the next page)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(finishBtn));

        finishBtn.click();
    }

    public String getSuccessMessage() {
        try {
            return successHeader.getText();
        } catch (Exception e) {
            return "";
        }
    }
}