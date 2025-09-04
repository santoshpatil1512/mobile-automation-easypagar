package mwb.easypagar.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class AppSelectPage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Using your provided XPath
    private By easyPagarApp = AppiumBy.xpath(
        "//android.widget.FrameLayout[@resource-id='android:id/content']" +
        "/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup" +
        "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup" +
        "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup" +
        "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup" +
        "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup" +
        "/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]" +
        "/android.widget.ImageView"
    );

    public AppSelectPage(AndroidDriver driver) {
        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    public void selectEasyPagar() {
        utils.clickWhenClickable(easyPagarApp, 10);
    }
}
