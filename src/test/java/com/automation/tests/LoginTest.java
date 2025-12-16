package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.automation.utils.TestListener.class)
public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData")
    public void testLogin(String email, String password) {
        driver.get(ConfigReader.getProperty("base.url"));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
        loginPage.login(email, password);

        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed for user: " + email);
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                { "test@example.com", "password123" }
        };
    }
}
