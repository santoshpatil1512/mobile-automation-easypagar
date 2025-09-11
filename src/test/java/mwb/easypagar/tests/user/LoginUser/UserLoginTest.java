package mwb.easypagar.tests.user.LoginUser;

import mwb.easypagar.base.BaseTest;
import mwb.easypagar.pages.AppSelectPage;
import mwb.easypagar.pages.LanguagePage;
import mwb.easypagar.pages.LoginPage;
import mwb.easypagar.pages.PostLoginFlowPage;
import org.testng.Assert;
import org.testng.annotations.Test;

// src/test/java/mwb/easypagar/tests/user/UserLoginTest.java
public class UserLoginTest extends BaseTest {
    @Test(priority = 1)
    public void testValidLogin() {
        AppSelectPage appSelect = new AppSelectPage(driver);
        appSelect.selectEasyPagar();

        LanguagePage langPage = new LanguagePage(driver);
        langPage.selectEnglish();

        LoginPage login = new LoginPage(driver);
        login.enterUsername("9999900009");
        login.enterPassword("1234567");
        login.selectRememberMe();
        login.tapLogin();

        PostLoginFlowPage postLogin = new PostLoginFlowPage(driver);
        postLogin.handleActiveDevicePopup();
        postLogin.verifyOtp();

        Assert.assertTrue(postLogin.isUserHomePageDisplayed(),
                "❌ User home not displayed after login!");
    }

}
