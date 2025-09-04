package mwb.easypagar.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class LoginPage {

    private AndroidDriver driver;
    private TestUtils utils;

    private By usernameField = AppiumBy.id("com.easypagar:id/username");
    private By passwordField = AppiumBy.id("com.easypagar:id/password");
    private By loginButton   = AppiumBy.id("com.easypagar:id/login");

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    public void enterUsername(String username) {
        utils.sendKeys(usernameField, username, 10);
    }

    public void enterPassword(String password) {
        utils.sendKeys(passwordField, password, 10);
    }

    public void tapLogin() {
        utils.clickWhenClickable(loginButton, 10);
    }
}
