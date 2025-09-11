package mwb.easypagar.pages.user;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class UserMessagePage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Locators
    private By messageSearchBarLocator = AppiumBy.xpath("//android.widget.EditText[@resource-id='text-input-outlined']");
    private By FirstMessageViewOnList = AppiumBy.xpath("(//android.view.ViewGroup[@resource-id='card'])[1]");

    private By clickAndReplayLocator = AppiumBy.xpath("//android.widget.EditText[@resource-id='text-input-outlined']");

    private By sendBtn = AppiumBy.xpath("//android.view.ViewGroup[@resource-id='right-icon-adornment-container']");

    // private By isMessageSentBackBtn = AppiumBy.xpath("//android.widget.TextView[@text='Back']");

    // Constructor
    public UserMessagePage(AndroidDriver driver) {

        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    // Actions
    public boolean messageSearchBar() {
        return utils.isElementPresent(messageSearchBarLocator, 10);
    }

    public void clickOnFirstmessage() {
        utils.clickWhenClickable(FirstMessageViewOnList, 10);
    }

    public void clickAndReplay() {
        utils.clickWhenClickable(clickAndReplayLocator, 10);
    }

    public void enterMessage(String msg) {
        utils.sendKeys(clickAndReplayLocator, msg, 0);

    }
    public void clickOnSend() {
        utils.clickWhenClickable(sendBtn, 10);
    }

    // public boolean isMessageSent() {
    //    return utils.isElementPresent(isMessageSentBackBtn, 10);
    // }

}
