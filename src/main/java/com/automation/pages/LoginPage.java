package com.automation.pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // Locators
    @FindBy(xpath = "//a[contains(text(), 'Signup / Login')]")
    private WebElement signupLoginButton;

    @FindBy(xpath = "//div[@class='login-form']//input[@data-qa='login-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//div[@class='login-form']//input[@data-qa='login-password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//div[@class='login-form']//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[contains(text(), 'Logout')]")
    private WebElement logoutButton;

    @FindBy(xpath = "//li//a[contains(text(), 'Logged in as')]")
    private WebElement loggedInAsText;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToLoginPage() {
        click(signupLoginButton);
    }

    public void login(String email, String password) {
        sendKeys(emailInput, email);
        sendKeys(passwordInput, password);
        click(loginButton);
    }

    public boolean isLoginSuccessful() {
        try {
            waitForVisibility(loggedInAsText);
            return loggedInAsText.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
