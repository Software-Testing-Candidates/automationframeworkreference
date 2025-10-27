package com.shire.tests;

import com.shire.base.BaseTest;
import com.shire.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Validates login with two-step email + password flow")
    public void testValidLogin() {
        String username = config.getProperty("username");
        String password = config.getProperty("password");

        new LoginPage(driver, wait)
        .enterEmail(config.getProperty("username"))
        .clickContinue()
        .enterPassword(config.getProperty("password"))
        .clickSignIn();
    }
}
