package mwb.easypagar.tests;

import mwb.easypagar.base.BaseTest;
import mwb.easypagar.pages.AppSelectPage;
import mwb.easypagar.pages.LanguagePage;
import mwb.easypagar.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        AppSelectPage appSelect = new AppSelectPage(driver);
        appSelect.selectEasyPagar();

        LanguagePage langPage = new LanguagePage(driver);
        langPage.selectEnglish();

        LoginPage login = new LoginPage(driver);
        login.enterUsername("testuser");
        login.enterPassword("password123");
        login.tapLogin();

        // TODO: add assertion here
    }
}
