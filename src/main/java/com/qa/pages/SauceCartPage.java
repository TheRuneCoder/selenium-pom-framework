package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.base.TestBase;
import java.util.ArrayList;
import java.util.List;

public class SauceCartPage extends TestBase {

    // --- LOCATORS ---
    @FindBy(className = "inventory_item_name")
    List<WebElement> cartItemNames;

    @FindBy(className = "cart_item")
    List<WebElement> cartItems;

    // FIX: Use XPath to specifically find buttons that say "Remove"
    @FindBy(xpath = "//button[text()='Remove']")
    List<WebElement> removeButtons;

    @FindBy(id = "checkout")
    WebElement checkoutBtn;

    public SauceCartPage() {
        PageFactory.initElements(driver, this);
    }

    // --- ACTIONS ---

    public List<String> getItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement item : cartItemNames) {
            names.add(item.getText());
        }
        return names;
    }

    public void removeItemByIndex(int index) {
        // Safe check to avoid index out of bounds errors
        if (index < removeButtons.size()) {
            removeButtons.get(index).click();
        } else {
            System.out.println("⚠️ Warning: Could not find Remove button at index " + index);
        }
    }

    public int getCartItemCount() {
        return cartItems.size(); // Counts the actual rows in the cart
    }

    public void clickCheckout() {
        checkoutBtn.click();
    }
}