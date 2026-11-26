package com.orangehrm.base;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** Starts a fresh browser for every test method and closes it afterwards. */
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected LoginPage openLoginPage() {
        return new LoginPage().open();
    }

    /** Logs in with the valid credentials stored in testdata.json. */
    protected DashboardPage loginAsAdmin() {
        Object[] creds = JsonDataReader.rows("validLogin", "username", "password")[0];
        return openLoginPage().loginAs((String) creds[0], (String) creds[1]);
    }
}
