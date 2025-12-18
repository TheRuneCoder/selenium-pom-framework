package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.base.TestBase;
import java.util.List;

public class AutomationSearchPage extends TestBase {

    @FindBy(name = "search")
    WebElement searchBox;

    @FindBy(css = "#search button")
    WebElement searchBtn;

    @FindBy(className = "product-thumb")
    List<WebElement> productResults;

    @FindBy(css = ".product-thumb h4 a")
    List<WebElement> productNames;

    @FindBy(xpath = "//p[contains(text(),'There is no product that matches')]")
    WebElement noResultsMsg;

    // --- WISHLIST & COMPARE SECTION (For TC5) ---

    // The "Heart" (Wishlist) button on the FIRST product result
    @FindBy(xpath = "(//button[@data-original-title='Add to Wish List'])[1]")
    WebElement firstWishlistBtn;

    // The "Exchange" (Compare) button on the FIRST product result
    @FindBy(xpath = "(//button[@data-original-title='Compare this Product'])[1]")
    WebElement firstCompareBtn;

    // The Green Success/Warning Alert at the top of the page
    @FindBy(css = ".alert-success")
    WebElement successAlert;

    // The "Product Compare (0)" link at the top
    @FindBy(id = "compare-total")
    WebElement compareLink;

    // The comparison table (only exists on the actual Compare Page)
    @FindBy(css = "#content table.table-bordered")
    WebElement compareTable;

    // tc6
    // "Add to Cart" button for the first product
    @FindBy(xpath = "(//span[text()='Add to Cart'])[1]/..")
    WebElement addToCartBtn;

    // "Checkout" link at the top right of the page
    @FindBy(xpath = "//span[text()='Checkout']")
    WebElement checkoutLink;

    // ==========================================
    // INITIALIZATION
    // ==========================================
    public AutomationSearchPage() {
        PageFactory.initElements(driver, this);
    }

    // ==========================================
    // ACTIONS
    // ==========================================
    public void clickFirstAddToCart() { // tc6
        addToCartBtn.click();
    }

    public void clickCheckoutLink() {
        checkoutLink.click();
    }

    // --- Search Actions (Used in TC4 & TC5) ---
    public void searchForItem(String keyword) {
        searchBox.clear();
        searchBox.sendKeys(keyword);
        searchBtn.click();
    }

    // --- Validation for TC4 (Search) ---
    public boolean doResultsContain(String keyword) {
        if (productNames.isEmpty())
            return false;

        for (WebElement name : productNames) {
            if (name.getText().toLowerCase().contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public boolean isNoResultMsgDisplayed() {
        try {
            return noResultsMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // --- Wishlist & Compare Actions (Used in TC5) ---
    public void clickFirstWishlist() {
        firstWishlistBtn.click();
    }

    public void clickFirstCompare() {
        firstCompareBtn.click();
    }

    public void goToComparePage() {
        compareLink.click();
    }

    public String getAlertText() {
        return successAlert.getText();
    }

    public boolean isCompareTableDisplayed() {
        try {
            return compareTable.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}