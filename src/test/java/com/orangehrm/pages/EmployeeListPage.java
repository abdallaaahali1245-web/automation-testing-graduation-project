package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class EmployeeListPage extends AuthenticatedPage {

    private static final By EMPLOYEE_NAME_INPUT = By.xpath(
            "//label[normalize-space()='Employee Name']"
                    + "/ancestor::div[contains(concat(' ',normalize-space(@class),' '),' oxd-input-group ')][1]//input");
    private static final By SEARCH_BUTTON = By.xpath("//button[normalize-space()='Search']");
    private static final By RESULT_ROWS = By.cssSelector(".oxd-table-body .oxd-table-card");
    // The "(n) Records Found" / "No Records Found" line shown above the results table.
    private static final By RECORD_INFO = By.xpath("//span[contains(@class,'oxd-text') and contains(.,'Record')]");
    private static final By ADD_EMPLOYEE_TAB = By.xpath(
            "//a[contains(@class,'oxd-topbar-body-nav-tab-item')][normalize-space()='Add Employee']");
    private static final By EMPLOYEE_LIST_TAB = By.xpath(
            "//a[contains(@class,'oxd-topbar-body-nav-tab-item')][normalize-space()='Employee List']");

    public EmployeeListPage() {
        visible(EMPLOYEE_NAME_INPUT);
        waitForLoaders();
    }

    @Step("Search employee by name: {name}")
    public EmployeeListPage searchByName(String name) {
        type(EMPLOYEE_NAME_INPUT, name);
        click(SEARCH_BUTTON);
        waitForRequestToFinish();
        return this;
    }

    /**
     * True when a result row contains every given text (case-insensitive). Polls until the
     * results refresh, so a stale table is never read.
     */
    @Step("Check results contain: {parts}")
    public boolean resultsContain(String... parts) {
        try {
            wait.until(d -> rowMatches(parts));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean rowMatches(String... parts) {
        List<WebElement> rows = driver.findElements(RESULT_ROWS);
        for (WebElement row : rows) {
            String text = row.getText().toLowerCase(Locale.ROOT);
            boolean all = true;
            for (String part : parts) {
                if (!text.contains(part.toLowerCase(Locale.ROOT))) {
                    all = false;
                    break;
                }
            }
            if (all) {
                return true;
            }
        }
        return false;
    }

    @Step("Check the 'No Records Found' message")
    public boolean isNoRecordsFoundDisplayed() {
        // Compare Selenium's getText() (which normalizes spaces) instead of matching raw XPath text.
        try {
            return wait.until(d -> {
                for (WebElement el : d.findElements(RECORD_INFO)) {
                    try {
                        if (el.isDisplayed() && el.getText().trim().equalsIgnoreCase("No Records Found")) {
                            return true;
                        }
                    } catch (StaleElementReferenceException ignored) {
                        // element was replaced while the page updated; keep checking
                    }
                }
                return false;
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Short description of what the page shows after a search; used in assertion failure messages. */
    public String describeVisibleFeedback() {
        return "field errors=" + safeTexts(By.cssSelector(".oxd-input-field-error-message"))
                + ", toasts=" + safeTexts(By.cssSelector(".oxd-toast"))
                + ", record info=" + safeTexts(
                By.xpath("//span[contains(@class,'oxd-text') and contains(.,'Record')]"));
    }

    private List<String> safeTexts(By locator) {
        List<String> out = new ArrayList<>();
        for (WebElement el : driver.findElements(locator)) {
            try {
                out.add(el.getText().trim());
            } catch (StaleElementReferenceException ignored) {
                // element was replaced while the page updated
            }
        }
        return out;
    }

    @Step("Open the Add Employee tab")
    public AddEmployeePage goToAddEmployee() {
        click(ADD_EMPLOYEE_TAB);
        waitForUrlContains("/pim/addEmployee");
        return new AddEmployeePage();
    }

    @Step("Open the Employee List tab")
    public EmployeeListPage goToEmployeeList() {
        click(EMPLOYEE_LIST_TAB);
        waitForUrlContains("/pim/viewEmployeeList");
        return new EmployeeListPage();
    }
}
