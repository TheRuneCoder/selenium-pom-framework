package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.base.TestBase;

public class QANavigationPage extends TestBase {

    @FindBy(linkText = "Hovers")
    WebElement hoversLink;

    @FindBy(xpath = "//h3[text()='Hovers']")
    WebElement hoversPageHeader;

    @FindBy(xpath = "(//img[@alt='User Avatar'])[1]")
    WebElement firstAvatar;

    @FindBy(xpath = "(//div[@class='figcaption']/h5)[1]")
    WebElement hiddenUserName;

    public QANavigationPage() {
        PageFactory.initElements(driver, this);
    }

    public void clickHoversLink() {
        hoversLink.click();
    }

    public void hoverOverFirstAvatar() {
        Actions action = new Actions(driver);
        action.moveToElement(firstAvatar).perform();
    }

    public boolean isHoversPageDisplayed() {
        try {
            return hoversPageHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserNameVisible() {
        try {
            return hiddenUserName.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getUserNameText() {
        return hiddenUserName.getText();
    }
}