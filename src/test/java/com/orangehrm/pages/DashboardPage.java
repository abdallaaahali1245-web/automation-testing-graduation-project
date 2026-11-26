package com.orangehrm.pages;

import io.qameta.allure.Step;

public class DashboardPage extends AuthenticatedPage {

    public DashboardPage() {
        waitForLoaders();
    }

    @Step("Navigate to PIM")
    public EmployeeListPage goToPim() {
        openSidebarMenu("PIM");
        waitForUrlContains("/pim/viewEmployeeList");
        return new EmployeeListPage();
    }

    @Step("Navigate to Admin")
    public UsersPage goToAdmin() {
        openSidebarMenu("Admin");
        waitForUrlContains("/admin/viewSystemUsers");
        return new UsersPage();
    }
}
