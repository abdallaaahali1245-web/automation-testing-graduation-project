package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AddUserPage extends AuthenticatedPage {

    private static final By FORM_HEADING = By.xpath("//h6[normalize-space()='Add User']");

    private static By fieldLabel(String label) {
        return By.xpath("//label[normalize-space()='" + label + "']");
    }

    public AddUserPage() {
        visible(FORM_HEADING);
        waitForLoaders();
    }

    @Step("Check the form field is displayed: {label}")
    public boolean isFieldDisplayed(String label) {
        return isDisplayed(fieldLabel(label));
    }
}
