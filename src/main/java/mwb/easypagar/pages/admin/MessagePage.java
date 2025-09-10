package mwb.easypagar.pages.admin;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class MessagePage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Locators
    private By fabButton = AppiumBy.xpath("//android.view.ViewGroup[@resource-id='fab-content']");
    private By messagePageView = AppiumBy.xpath("//android.view.View[@text='Messages']");


    // Constructor
    public MessagePage(AndroidDriver driver) {

        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    // Actions
    public boolean isFabDisplayed() {
        return utils.isElementPresent(messagePageView, 10);
    }

    public void clickOnFab() {
        utils.clickWhenClickable(fabButton, 10);
    }

    public boolean isMessageHistoryDisplayed() {
        return utils.isElementPresent(messagePageView, 10);
    }

}
