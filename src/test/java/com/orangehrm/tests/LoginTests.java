package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @DataProvider(name = "validLogin")
    public Object[][] validLogin() {
        return JsonDataReader.rows("validLogin", "username", "password");
    }

    @DataProvider(name = "invalidLogin")
    public Object[][] invalidLogin() {
        return JsonDataReader.rows("invalidLogin", "username", "password");
    }

    @Test(dataProvider = "validLogin", description = "TC01 - Login with valid credentials")
    public void tc01_loginWithValidCredentials(String username, String password) {
        LoginPage login = openLoginPage();
        DashboardPage dashboard = login.loginAs(username, password);

        Allure.step("Assert the URL contains /dashboard/index", () ->
                Assert.assertTrue(dashboard.currentUrl().contains("/dashboard/index"),
                        "Unexpected URL: " + dashboard.currentUrl()));
        Allure.step("Assert the 'Dashboard' header is displayed", () ->
                Assert.assertTrue(dashboard.isHeaderDisplayed("Dashboard"),
                        "Dashboard header was not displayed"));
    }

    @Test(dataProvider = "invalidLogin", description = "TC02 - Login with invalid credentials")
    public void tc02_loginWithInvalidCredentials(String username, String password) {
        LoginPage login = openLoginPage().attemptLogin(username, password);

        Allure.step("Assert the error message 'Invalid credentials' is displayed", () -> {
            Assert.assertTrue(login.isErrorMessageDisplayed(), "Error message was not displayed");
            Assert.assertEquals(login.getErrorMessage(), "Invalid credentials");
        });
    }

    @Test(description = "TC03 - Login with empty fields")
    public void tc03_loginWithEmptyFields() {
        LoginPage login = openLoginPage();
        login.clickLogin();

        Allure.step("Assert 'Required' appears under the Username field", () ->
                Assert.assertEquals(login.getUsernameRequiredMessage(), "Required"));
        Allure.step("Assert 'Required' appears under the Password field", () ->
                Assert.assertEquals(login.getPasswordRequiredMessage(), "Required"));
    }
}
