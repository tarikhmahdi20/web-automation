package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BasePage {

    // --- Sign Up / Login Entry ---
    // Using user provided xpath: //a[@href='/login'] which is equivalent to 'Signup
    // / Login' link
    @FindBy(xpath = "//a[@href='/login']")
    private WebElement loginLink;

    // --- Initial Signup Form ---
    @FindBy(xpath = "//div[@class='signup-form']//input[@data-qa='signup-name']")
    private WebElement nameInput;

    @FindBy(xpath = "//div[@class='signup-form']//input[@data-qa='signup-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//div[@class='signup-form']//button[@data-qa='signup-button']")
    private WebElement signupButton;

    // --- Account Information Form ---
    @FindBy(id = "id_gender1") // Mr
    private WebElement titleMr;

    @FindBy(id = "id_gender2") // Mrs
    private WebElement titleMrs;

    @FindBy(xpath = "//input[@data-qa='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//select[@data-qa='days']")
    private WebElement daysSelect;

    @FindBy(xpath = "//select[@data-qa='months']")
    private WebElement monthsSelect;

    @FindBy(xpath = "//select[@data-qa='years']")
    private WebElement yearsSelect;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement offersCheckbox;

    // --- Address Information ---
    @FindBy(xpath = "//input[@data-qa='first_name']")
    private WebElement firstNameInput;

    @FindBy(xpath = "//input[@data-qa='last_name']")
    private WebElement lastNameInput;

    @FindBy(xpath = "//input[@data-qa='company']")
    private WebElement companyInput;

    @FindBy(xpath = "//input[@data-qa='address']")
    private WebElement address1Input;

    @FindBy(xpath = "//input[@data-qa='address2']")
    private WebElement address2Input;

    @FindBy(xpath = "//select[@data-qa='country']")
    private WebElement countrySelect;

    @FindBy(xpath = "//input[@data-qa='state']")
    private WebElement stateInput;

    @FindBy(xpath = "//input[@data-qa='city']")
    private WebElement cityInput;

    @FindBy(xpath = "//input[@data-qa='zipcode']")
    private WebElement zipcodeInput;

    @FindBy(xpath = "//input[@data-qa='mobile_number']")
    private WebElement mobileInput;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(xpath = "//h2[@data-qa='account-created']")
    private WebElement accountCreatedText;

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    @FindBy(xpath = "//a[contains(text(), 'Delete Account')]")
    private WebElement deleteAccountButton;

    @FindBy(xpath = "//h2[@data-qa='account-deleted']")
    private WebElement accountDeletedText;

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToLoginSignup() {
        click(loginLink);
    }

    public void fillInitialSignup(String name, String email) {
        sendKeys(nameInput, name);
        sendKeys(emailInput, email);
        click(signupButton);
    }

    public void fillAccountDetails(String password, String day, String month, String year,
            String firstName, String lastName, String company,
            String address1, String address2, String country,
            String state, String city, String zipcode, String mobile) {

        click(titleMr); // Defaulting to Mr for now
        sendKeys(passwordInput, password);

        new Select(daysSelect).selectByVisibleText(day);
        new Select(monthsSelect).selectByVisibleText(month);
        new Select(yearsSelect).selectByVisibleText(year);

        click(newsletterCheckbox);
        click(offersCheckbox);

        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(companyInput, company);
        sendKeys(address1Input, address1);
        sendKeys(address2Input, address2);

        new Select(countrySelect).selectByVisibleText(country);

        sendKeys(stateInput, state);
        sendKeys(cityInput, city);
        sendKeys(zipcodeInput, zipcode);
        sendKeys(mobileInput, mobile);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }

    public boolean isAccountCreated() {
        try {
            waitForVisibility(accountCreatedText);
            return accountCreatedText.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void deleteAccount() {
        try {
            click(continueButton);
            click(deleteAccountButton);
            waitForVisibility(accountDeletedText);
        } catch (Exception e) {
            // ignore
        }
    }
}
