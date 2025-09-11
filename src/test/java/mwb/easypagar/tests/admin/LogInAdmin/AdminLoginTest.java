package mwb.easypagar.tests.admin.LogInAdmin;

import mwb.easypagar.base.BaseTest;
import mwb.easypagar.pages.AppSelectPage;
import mwb.easypagar.pages.LanguagePage;
import mwb.easypagar.pages.LoginPage;
import mwb.easypagar.pages.PostLoginFlowPage;
import org.testng.Assert;
import org.testng.annotations.Test;


    public class AdminLoginTest extends BaseTest {
        @Test(priority = 1)
        public void testValidLogin() {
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
    
            Assert.assertTrue(postLogin.isAdminDashboardDisplayed(),
                    "❌ Admin dashboard was not displayed after login!");
        }
        @Test(priority = 2)
        public void testInvalidPassword() {
            AppSelectPage appSelect = new AppSelectPage(driver);
            appSelect.selectEasyPagar();
    
            LanguagePage langPage = new LanguagePage(driver);
            langPage.selectEnglish();
    
            LoginPage login = new LoginPage(driver);
            login.enterUsername("9999900000");
            login.enterPassword("wrongpass");
            login.tapLogin();
    
            Assert.assertTrue(login.isErrorMessageDisplayed(),
                    "❌ Error message was not displayed for invalid password!");
        }
    }

