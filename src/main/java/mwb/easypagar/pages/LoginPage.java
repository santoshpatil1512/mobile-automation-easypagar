package mwb.easypagar.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class LoginPage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Using your provided XPaths
    private By usernameField = AppiumBy.xpath("//android.widget.EditText[@resource-id='text-input-flat' and @text='Enter E-Mail ID/Mobile Number *']");
    private By passwordField = AppiumBy.xpath("//android.widget.EditText[@resource-id='text-input-flat' and @text='Password *']");
    private By loginButton   = AppiumBy.xpath("//android.view.ViewGroup[@content-desc='Log In']");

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
