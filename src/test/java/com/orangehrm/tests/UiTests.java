package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UiTests extends BaseTest {

    private static final List<String> EXPECTED_MENU = Arrays.asList(
            "Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard", "Directory");

    @Test(description = "TC10 - Verify the OrangeHRM footer/branding link")
    public void tc10_verifyFooterBrandingLink() {
        DashboardPage dashboard = loginAsAdmin();

        Allure.step("Assert the footer text contains 'OrangeHRM, Inc'", () ->
                Assert.assertTrue(dashboard.getFooterText().contains("OrangeHRM, Inc"),
                        "Footer text was: " + dashboard.getFooterText()));

        String newTabUrl = dashboard.clickFooterLinkAndGetNewTabUrl();

        Allure.step("Assert the new tab URL contains orangehrm.com", () ->
                Assert.assertTrue(newTabUrl.contains("orangehrm.com"), "New tab URL was: " + newTabUrl));
    }

    @Test(description = "TC11 - Verify sidebar menu UI")
    public void tc11_verifySidebarMenu() {
        DashboardPage dashboard = loginAsAdmin();
        List<String> actual = dashboard.getSidebarMenuNames();

        Allure.step("Assert the sidebar contains all expected menu items", () -> {
            List<String> missing = new ArrayList<>(EXPECTED_MENU);
            missing.removeAll(actual);
            Assert.assertTrue(missing.isEmpty(),
                    "Missing menu items: " + missing + " (found: " + actual + ")");
        });
    }
}
