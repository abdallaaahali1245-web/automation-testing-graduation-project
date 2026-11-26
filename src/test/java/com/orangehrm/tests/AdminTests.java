package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.AddUserPage;
import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminTests extends BaseTest {

    @Test(description = "TC09 - Verify Admin > Add User page")
    public void tc09_verifyAddUserPage() {
        AddUserPage form = loginAsAdmin().goToAdmin().clickAdd();

        for (String field : new String[]{"User Role", "Employee Name", "Username", "Password"}) {
            Allure.step("Assert the '" + field + "' field is displayed", () ->
                    Assert.assertTrue(form.isFieldDisplayed(field), "Field not displayed: " + field));
        }
    }
}
