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
        login.enterUsername("9999900000");
        login.enterPassword("1234567");
        login.tapLogin();

        // TODO: add assertion here
    }
}
