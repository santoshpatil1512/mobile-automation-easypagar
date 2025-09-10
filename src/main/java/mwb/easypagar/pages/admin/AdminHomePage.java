package mwb.easypagar.pages.admin;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class AdminHomePage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Locators
    private By messageCard = AppiumBy.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup");
//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup
    // Constructor
    public AdminHomePage(AndroidDriver driver) {

        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    // // Actions
    // public void openMessages() {
    // driver.findElement(messageCard).click();
    // }

    public void openMessages() {
        utils.clickWhenClickable(messageCard, 10);
    }

    public boolean isMessageCardDisplayed() {
        return driver.findElement(messageCard).isDisplayed();
    }
}
