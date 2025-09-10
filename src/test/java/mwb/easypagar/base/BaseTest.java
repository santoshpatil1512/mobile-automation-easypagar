package mwb.easypagar.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {
    protected AndroidDriver driver;

    @BeforeClass
    public void setup() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        // 1. Device info(Emulator-5554)
        // options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        // 1. Real Device Info

        options.setDeviceName("Android Device"); // name is logical, not strict
        options.setUdid("8HN7RSTGQ8LJNFGA"); // your real device UDID

        // 2. App under test
        options.setApp(System.getProperty("user.dir") + "/apps/EP117_02-09-25.apk");

        // 3. Permissions / resets
        options.setCapability("autoGrantPermissions", true);
        // options.setCapability("noReset", false);
        options.setCapability("fullReset", true);

        // 4. Extra: ignore hidden API policy error
        options.setCapability("ignoreHiddenApiPolicyError", true);

        // 5. Initialize driver
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}