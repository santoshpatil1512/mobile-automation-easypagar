package mwb.easypagar.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestUtils {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public TestUtils(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Default timeout
    }

    // Basic element interaction methods
    public WebElement waitForVisible(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickWhenClickable(By locator, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        WebElement el = customWait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
    }

    public void sendKeys(By locator, String text, int timeoutSeconds) {
        WebElement el = waitForVisible(locator, timeoutSeconds);
        el.clear();
        el.sendKeys(text);
    }

    public boolean isElementPresent(By locator, int timeoutSeconds) {
        try {
            waitForVisible(locator, timeoutSeconds);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
