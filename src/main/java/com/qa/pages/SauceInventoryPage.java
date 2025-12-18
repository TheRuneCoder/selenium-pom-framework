package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.qa.base.TestBase;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SauceInventoryPage extends TestBase {

    // ==========================================
    // LOCATORS (Elements)
    // ==========================================

    // --- CART & INVENTORY (TC3) ---
    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    WebElement cartBadge;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement addBackpackBtn;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    WebElement addBikeLightBtn;

    // --- SORTING (TC2) ---
    @FindBy(className = "product_sort_container")
    WebElement sortDropdown;

    @FindBy(className = "inventory_item_price")
    List<WebElement> itemPrices;

    // --- MENU & NAVIGATION (TC9 & TC10) ---
    @FindBy(id = "react-burger-menu-btn")
    WebElement burgerMenuBtn;

    @FindBy(id = "logout_sidebar_link")
    WebElement logoutLink;

    @FindBy(id = "about_sidebar_link")
    WebElement aboutLink;

    // ==========================================
    // INITIALIZATION
    // ==========================================
    public SauceInventoryPage() {
        PageFactory.initElements(driver, this);
    }

    // ==========================================
    // ACTIONS
    // ==========================================

    // --- Cart Actions (TC3) ---
    public void addToCart(int count) {
        if (count >= 1)
            addBackpackBtn.click();
        if (count >= 2)
            addBikeLightBtn.click();
    }

    public void clickCart() {
        cartIcon.click();
    }

    public int getCartCount() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }

    // --- Sorting Actions (TC2) ---
    public void selectSort(String value) {
        Select select = new Select(sortDropdown);
        select.selectByValue(value);
    }

    public List<Double> getPriceList() {
        List<Double> prices = new ArrayList<>();
        for (WebElement priceElement : itemPrices) {
            // Remove the '$' symbol and parse to Double for comparison
            String priceText = priceElement.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    // --- Session & Navigation Actions (TC9 & TC10) ---

    // Helper method to open menu and wait for items to be clickable
    private void openMenuAndWait(WebElement elementToWaitFor) {
        burgerMenuBtn.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(elementToWaitFor));
    }

    public void logout() {
        openMenuAndWait(logoutLink);
        logoutLink.click();
    }

    public void clickAboutLink() {
        openMenuAndWait(aboutLink);
        aboutLink.click();
    }
}