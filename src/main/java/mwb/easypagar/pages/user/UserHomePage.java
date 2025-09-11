package mwb.easypagar.pages.user;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class UserHomePage {
    private AndroidDriver driver;
    private TestUtils utils;

    // Locators
    private By messageCard = AppiumBy.xpath("//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[8]/android.view.ViewGroup");
  
    // Constructor
    public UserHomePage(AndroidDriver driver) {

        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    public boolean isMessageCardDisplayed() {
        return driver.findElement(messageCard).isDisplayed();
    }

    public void openMessages() {
        utils.clickWhenClickable(messageCard, 10);
    }

}
