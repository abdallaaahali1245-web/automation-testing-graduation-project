package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AddEmployeePage extends AuthenticatedPage {

    private static final By FIRST_NAME = By.name("firstName");
    private static final By LAST_NAME = By.name("lastName");
    private static final By SAVE_BUTTON = By.cssSelector("button[type='submit']");
    private static final By EMPLOYEE_LIST_TAB = By.xpath(
            "//a[contains(@class,'oxd-topbar-body-nav-tab-item')][normalize-space()='Employee List']");

    private static By requiredMessageFor(String inputName) {
        return By.xpath("//input[@name='" + inputName + "']"
                + "/ancestor::div[contains(concat(' ',normalize-space(@class),' '),' oxd-input-group ')][1]"
                + "//span[contains(@class,'oxd-input-field-error-message')]");
    }

    public AddEmployeePage() {
        visible(FIRST_NAME);
        waitForLoaders();
    }

    public boolean isFirstNameFieldDisplayed() {
        return isDisplayed(FIRST_NAME);
    }

    public boolean isLastNameFieldDisplayed() {
        return isDisplayed(LAST_NAME);
    }

    @Step("Enter first name: {firstName}")
    public AddEmployeePage enterFirstName(String firstName) {
        type(FIRST_NAME, firstName);
        return this;
    }

    @Step("Enter last name: {lastName}")
    public AddEmployeePage enterLastName(String lastName) {
        type(LAST_NAME, lastName);
        return this;
    }

    @Step("Click Save")
    public void clickSave() {
        click(SAVE_BUTTON);
    }

    /** Saves a valid employee and waits for the Personal Details page. */
    @Step("Save the new employee")
    public PersonalDetailsPage saveAndOpenPersonalDetails() {
        clickSave();
        waitForUrlContains("/pim/viewPersonalDetails/empNumber/");
        return new PersonalDetailsPage();
    }

    @Step("Read the 'First Name' validation message")
    public String getFirstNameRequiredMessage() {
        return textOf(requiredMessageFor("firstName"));
    }

    @Step("Open the Employee List tab")
    public EmployeeListPage goToEmployeeList() {
        click(EMPLOYEE_LIST_TAB);
        waitForUrlContains("/pim/viewEmployeeList");
        return new EmployeeListPage();
    }
}
