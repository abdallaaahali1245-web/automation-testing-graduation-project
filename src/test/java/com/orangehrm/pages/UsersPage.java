package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class UsersPage extends AuthenticatedPage {

    private static final By ADD_BUTTON = By.xpath("//button[normalize-space()='Add']");

    public UsersPage() {
        visible(ADD_BUTTON);
        waitForLoaders();
    }

    @Step("Click Add")
    public AddUserPage clickAdd() {
        click(ADD_BUTTON);
        waitForUrlContains("/admin/saveSystemUser");
        return new AddUserPage();
    }
}
