package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.EmployeeListPage;
import com.orangehrm.pages.PersonalDetailsPage;
import com.orangehrm.utils.JsonDataReader;
import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PimTests extends BaseTest {

    @DataProvider(name = "knownEmployee")
    public Object[][] knownEmployee() {
        return JsonDataReader.rows("knownEmployee", "searchName");
    }

    @DataProvider(name = "nonExistingEmployee")
    public Object[][] nonExistingEmployee() {
        return JsonDataReader.rows("nonExistingEmployee", "searchName");
    }

    @DataProvider(name = "newEmployee")
    public Object[][] newEmployee() {
        return JsonDataReader.rows("newEmployee", "firstName", "lastName");
    }

    @DataProvider(name = "emptyFirstNameEmployee")
    public Object[][] emptyFirstNameEmployee() {
        return JsonDataReader.rows("emptyFirstNameEmployee", "lastName");
    }

    @Test(dataProvider = "knownEmployee", description = "TC04 - Search for an employee (PIM module)")
    public void tc04_searchForEmployee(String searchName) {
        EmployeeListPage list = loginAsAdmin().goToPim();
        list.searchByName(searchName);

        Allure.step("Assert the results table contains '" + searchName + "'", () ->
                Assert.assertTrue(list.resultsContain(searchName),
                        "No result row contained '" + searchName
                                + "'. The demo site's data can change; update testdata.json if needed."));
    }

    @Test(dataProvider = "nonExistingEmployee", description = "TC05 - Search for a non-existing employee")
    public void tc05_searchForNonExistingEmployee(String searchName) {
        EmployeeListPage list = loginAsAdmin().goToPim();
        list.searchByName(searchName);

        Allure.step("Assert the message 'No Records Found' is displayed", () ->
                Assert.assertTrue(list.isNoRecordsFoundDisplayed(),
                        "'No Records Found' was not displayed. Page showed: "
                                + list.describeVisibleFeedback()));
    }

    @Test(description = "TC06 - Open Add Employee page")
    public void tc06_openAddEmployeePage() {
        AddEmployeePage add = loginAsAdmin().goToPim().goToAddEmployee();

        Allure.step("Assert the URL contains /pim/addEmployee", () ->
                Assert.assertTrue(add.currentUrl().contains("/pim/addEmployee"),
                        "Unexpected URL: " + add.currentUrl()));
        Allure.step("Assert the 'First Name' and 'Last Name' fields are displayed", () -> {
            Assert.assertTrue(add.isFirstNameFieldDisplayed(), "First Name field not displayed");
            Assert.assertTrue(add.isLastNameFieldDisplayed(), "Last Name field not displayed");
        });
    }

    @Test(dataProvider = "emptyFirstNameEmployee",
            description = "TC07 - Add a new employee with an empty required field")
    public void tc07_addEmployeeWithEmptyFirstName(String lastName) {
        AddEmployeePage add = loginAsAdmin().goToPim().goToAddEmployee();
        add.enterLastName(lastName).clickSave();

        Allure.step("Assert the validation error 'Required' is displayed under First Name", () ->
                Assert.assertEquals(add.getFirstNameRequiredMessage(), "Required"));
    }

    @Test(dataProvider = "newEmployee", description = "TC08 - End-to-end: add a new employee successfully")
    public void tc08_addNewEmployeeEndToEnd(String firstName, String lastName) {
        AddEmployeePage add = loginAsAdmin().goToPim().goToAddEmployee();
        add.enterFirstName(firstName).enterLastName(lastName);
        PersonalDetailsPage details = add.saveAndOpenPersonalDetails();

        Allure.step("Assert the Personal Details page opens for the new employee", () ->
                Assert.assertTrue(details.isPersonalDetailsDisplayed(), "Personal Details page not displayed"));

        EmployeeListPage list = details.goToPim();
        list.searchByName(firstName + " " + lastName);

        Allure.step("Assert the new employee appears in the results", () ->
                Assert.assertTrue(list.resultsContain(firstName, lastName),
                        "New employee '" + firstName + " " + lastName + "' not found in the list"));
    }
}
