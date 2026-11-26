package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PersonalDetailsPage extends AuthenticatedPage {

    private static final By PERSONAL_DETAILS_HEADING =
            By.xpath("//h6[normalize-space()='Personal Details']");

    public PersonalDetailsPage() {
        visible(PERSONAL_DETAILS_HEADING);
        waitForLoaders();
    }

    @Step("Check the Personal Details page is displayed")
    public boolean isPersonalDetailsDisplayed() {
        return isDisplayed(PERSONAL_DETAILS_HEADING);
    }

    @Step("Navigate to PIM")
    public EmployeeListPage goToPim() {
        openSidebarMenu("PIM");
        waitForUrlContains("/pim/viewEmployeeList");
        return new EmployeeListPage();
    }
}
