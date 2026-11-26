package com.orangehrm.pages;

import com.orangehrm.base.DriverFactory;
import com.orangehrm.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Shared helpers for all page objects. Every interaction uses explicit waits (no Thread.sleep). */
public abstract class BasePage {

    /** Spinners shown by OrangeHRM while a page, form or table is loading. */
    private static final By LOADERS = By.cssSelector(".oxd-loading-spinner, .oxd-form-loader, .oxd-table-loader");

    private static final By FOOTER_TEXT =
            By.xpath("//p[contains(@class,'orangehrm-copyright')][contains(normalize-space(.),'OrangeHRM, Inc')]");
    private static final By FOOTER_LINK = By.xpath("//a[normalize-space(.)='OrangeHRM, Inc']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.explicitWait()));
    }

    // ---------- waits ----------

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until no OrangeHRM loading spinner is visible. */
    protected void waitForLoaders() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(LOADERS));
    }

    /**
     * Use right after an action that triggers a request (Search, Save): gives the spinner a short
     * chance to appear, then waits for it to disappear, so stale content is not read.
     */
    protected void waitForRequestToFinish() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.presenceOfElementLocated(LOADERS));
        } catch (TimeoutException ignored) {
            // the request may already be finished
        }
        waitForLoaders();
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    // ---------- actions ----------

    protected void click(By locator) {
        waitForLoaders();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.clear();
        el.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }

    /** True if the element becomes visible within the explicit-wait time. */
    protected boolean isDisplayed(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected List<String> textsOf(By locator) {
        List<WebElement> els = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        List<String> out = new ArrayList<>();
        for (WebElement e : els) {
            out.add(e.getText().trim());
        }
        return out;
    }

    protected void scrollIntoView(By locator) {
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }

    // ---------- footer / branding (present on the login page and on every logged-in page) ----------

    public String getFooterText() {
        scrollIntoView(FOOTER_TEXT);
        return textOf(FOOTER_TEXT);
    }

    /** Clicks the "OrangeHRM, Inc" link, switches to the tab it opens and returns that tab's URL. */
    public String clickFooterLinkAndGetNewTabUrl() {
        String original = driver.getWindowHandle();
        scrollIntoView(FOOTER_LINK);
        click(FOOTER_LINK);
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(original)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        wait.until(ExpectedConditions.urlContains("orangehrm.com"));
        String url = driver.getCurrentUrl();
        driver.close();
        driver.switchTo().window(original);
        return url;
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
