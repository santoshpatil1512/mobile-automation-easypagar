package mwb.easypagar.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class LanguagePage {

    private AndroidDriver driver;
    private TestUtils utils;

     private By englishBtn = AppiumBy.xpath("//android.view.ViewGroup[@content-desc='English']/android.widget.ImageView");

    public LanguagePage(AndroidDriver driver) {
        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    public void selectEnglish() {
        utils.clickWhenClickable(englishBtn, 10);
    }
}
