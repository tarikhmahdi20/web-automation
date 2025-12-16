package com.automation.tests;

import com.automation.pages.SignupPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.automation.utils.TestListener.class)
public class SignupTest extends BaseTest {

    @Test
    public void testSignup() {
        driver.get(ConfigReader.getProperty("base.url"));

        SignupPage signupPage = new SignupPage(driver);
        signupPage.navigateToLoginSignup();

        // Hardcoded data as requested for now (to ensure we fill it up)
        // Using a random email to ensure uniqueness on every run if possible,
        // or just a static one that might fail if already exists.
        // Best to use a timestamp-based email.
        String timestamp = String.valueOf(System.currentTimeMillis());
        String name = "Test User";
        String email = "auto_user_" + timestamp + "@example.com";

        signupPage.fillInitialSignup(name, email);

        signupPage.fillAccountDetails(
                "Password123",
                "15", "March", "1990",
                "Test", "User", "Test Company",
                "123 Test St", "Apt 4B", "India",
                "Delhi", "New Delhi", "110001", "9876543210");

        signupPage.clickCreateAccount();

        Assert.assertTrue(signupPage.isAccountCreated(), "Account creation failed!");

        // Optional: Delete account to clean up
        signupPage.deleteAccount();
    }
}
