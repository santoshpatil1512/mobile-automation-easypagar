package mwb.easypagar.pages.admin;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import mwb.easypagar.utils.TestUtils;
import org.openqa.selenium.By;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.AndroidKey;

public class CreateMessagePage {

    private AndroidDriver driver;
    private TestUtils utils;

    // Locators (replace with actual IDs from app)
    private By branchDropdown = AppiumBy.xpath("//android.widget.TextView[@text='Select Branch *']");

    private By departmentDropdown = AppiumBy.xpath("//android.widget.TextView[@text='Select Dept *']");

    private By employeeDropdown = AppiumBy.xpath("//android.widget.TextView[@text='Select Employee *']");

    // private By messageBox = AppiumBy.id("text-input-outline");
    private By messagebox = AppiumBy.xpath("//android.widget.EditText[@resource-id='text-input-outlined']");

    // private By uploadImageBtn = AppiumBy.accessibilityId(", Upload Image");

    private By sendBtn = AppiumBy.accessibilityId("Send");

    // Constructor
    public CreateMessagePage(AndroidDriver driver) {
        this.driver = driver;
        this.utils = new TestUtils(driver);
    }

    public void selectBranch(String branchName) {
        utils.clickWhenClickable(branchDropdown, 10);
        utils.clickWhenClickable(AppiumBy.xpath("//android.widget.TextView[@text='" + branchName + "']"), 10);
    }

    public void selectDepartment(String deptName) {
        utils.clickWhenClickable(departmentDropdown, 10);
        utils.clickWhenClickable(AppiumBy.xpath("//android.widget.TextView[@text='" + deptName + "']"), 10);
    }

    public void selectEmployee(String empName) {
        utils.clickWhenClickable(employeeDropdown, 10);
        utils.clickWhenClickable(AppiumBy.xpath("//android.widget.TextView[@text='" + empName + "']"), 10);

        // 🔑 Close dropdown after selecting employee
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void enterMessage(String msg) {


        // Wait for the message box and type
        utils.sendKeys(messagebox, msg, 10);


        // Close keyboard (optional, keeps UI clean)
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void clickSend() {
        utils.clickWhenClickable(sendBtn, 10);
    }
}