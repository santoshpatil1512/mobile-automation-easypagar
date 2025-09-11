package mwb.easypagar.tests.admin.AdminMessageModul;


import mwb.easypagar.base.BaseTest;
import mwb.easypagar.pages.admin.AdminHomePage;
import mwb.easypagar.pages.admin.MessagePage;
import mwb.easypagar.pages.admin.CreateMessagePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import mwb.easypagar.pages.AppSelectPage;
import mwb.easypagar.pages.LanguagePage;
import mwb.easypagar.pages.LoginPage;
import mwb.easypagar.pages.PostLoginFlowPage;

public class MessageTest extends BaseTest {

    @Test
    public void testSendMessageAsAdmin() {
        AppSelectPage appSelect = new AppSelectPage(driver);
        appSelect.selectEasyPagar();

        LanguagePage langPage = new LanguagePage(driver);
        langPage.selectEnglish();

        LoginPage login = new LoginPage(driver);
        login.enterUsername("9999900000");
        login.enterPassword("1234567");
        login.selectRememberMe();
        login.tapLogin();

        PostLoginFlowPage postLogin = new PostLoginFlowPage(driver);
        postLogin.handleActiveDevicePopup();
        postLogin.verifyOtp();

        AdminHomePage homePage = new AdminHomePage(driver);
        Assert.assertTrue(homePage.isMessageCardDisplayed(), "Message card is not visible on Admin Home");
        homePage.openMessages();

        MessagePage msgPage = new MessagePage(driver);
        Assert.assertTrue(msgPage.isFabDisplayed(), "FAB button is not visible on Message Page");
        msgPage.clickOnFab();

        CreateMessagePage createMsg = new CreateMessagePage(driver);
        createMsg.selectBranch("All Branch");
        createMsg.selectDepartment("All Department");
        createMsg.selectEmployee("Saraswati Desai");
        // createMsg.selectEmployee("Santosh Komal");
        createMsg.enterMessage("Automation Test Message to saraswati");
        createMsg.clickSend();

        // ✅ Assertion - Message should appear in history after sending
        Assert.assertTrue(msgPage.isMessageHistoryDisplayed(), "Message history not updated after sending");
    }
}

