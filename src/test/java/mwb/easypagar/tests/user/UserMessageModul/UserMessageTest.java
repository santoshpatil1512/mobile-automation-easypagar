package mwb.easypagar.tests.user.UserMessageModul;

import mwb.easypagar.base.BaseTest;
import mwb.easypagar.pages.AppSelectPage;
import mwb.easypagar.pages.LanguagePage;
import mwb.easypagar.pages.LoginPage;
import mwb.easypagar.pages.PostLoginFlowPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import mwb.easypagar.pages.user.UserMessagePage;
import mwb.easypagar.pages.user.UserHomePage;

public class UserMessageTest extends BaseTest {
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

        UserHomePage homePage = new UserHomePage(driver);
        Assert.assertTrue(homePage.isMessageCardDisplayed(), "Message card is not visible on Admin Home");
        homePage.openMessages();

        UserMessagePage msgPage = new UserMessagePage(driver);
        Assert.assertTrue(msgPage.messageSearchBar(), "FAB button is not visible on Message Page");
        msgPage.clickOnFirstmessage();
        msgPage.clickAndReplay();
        msgPage.enterMessage("User replay");
        msgPage.clickOnSend();


        // Assert.assertTrue(msgPage.isMessageSent(), "Message history not updated after sending");
    }

}
