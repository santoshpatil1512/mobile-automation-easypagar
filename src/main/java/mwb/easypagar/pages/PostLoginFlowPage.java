package mwb.easypagar.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;

public class PostLoginFlowPage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Alert Popup

    public By yesButton = AppiumBy.id("android:id/button1");

    // OTP Verification
    private By verifyButton = AppiumBy.xpath("//android.widget.TextView[@text='Verify']");
    

    // Home Page element of Admin (unique identifier)
    private By MyEmployee = AppiumBy.xpath("//android.widget.TextView[@text='My Employee']");

    // Home Page element of User (unique identifier)
    private By myAttendance = AppiumBy.xpath("//android.widget.TextView[@text='My Attendance']");

    public PostLoginFlowPage(AndroidDriver driver) {
        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    public void handleActiveDevicePopup() {
        // Only click YES if popup is displayed
        if (utils.isElementPresent(yesButton, 5)) {
            utils.clickWhenClickable(yesButton, 5);
        }
    }

    public void verifyOtp() {

        if (utils.isElementPresent(verifyButton, 5)) {
            utils.clickWhenClickable(verifyButton, 10);
        }
    }



    public boolean isAdminDashboardDisplayed() {
        return utils.isElementPresent(MyEmployee, 10);
    }

    public boolean isUserHomePageDisplayed() {
        return utils.isElementPresent(myAttendance, 10);
    }
}
