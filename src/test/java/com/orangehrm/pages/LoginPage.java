package com.orangehrm.pages;

import com.orangehrm.utils.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By ERROR_ALERT = By.cssSelector(".oxd-alert-content-text");

    private static By requiredMessageFor(String inputName) {
        return By.xpath("//input[@name='" + inputName + "']"
                + "/ancestor::div[contains(concat(' ',normalize-space(@class),' '),' oxd-input-group ')][1]"
                + "//span[contains(@class,'oxd-input-field-error-message')]");
    }

    @Step("Open the login page")
    public LoginPage open() {
        driver.get(ConfigReader.baseUrl() + "auth/login");
        visible(USERNAME);
        return this;
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        type(USERNAME, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(PASSWORD, password);
        return this;
    }

    @Step("Click Login")
    public void clickLogin() {
        click(LOGIN_BUTTON);
    }

    /** Successful login: fills the form, submits and waits for the dashboard URL. */
    @Step("Log in with valid credentials")
    public DashboardPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        waitForUrlContains("/dashboard/index");
        return new DashboardPage();
    }

    @Step("Log in with invalid credentials")
    public LoginPage attemptLogin(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    @Step("Read the login error message")
    public String getErrorMessage() {
        return textOf(ERROR_ALERT);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(ERROR_ALERT);
    }

    @Step("Read the validation message under Username")
    public String getUsernameRequiredMessage() {
        return textOf(requiredMessageFor("username"));
    }

    @Step("Read the validation message under Password")
    public String getPasswordRequiredMessage() {
        return textOf(requiredMessageFor("password"));
    }
}
