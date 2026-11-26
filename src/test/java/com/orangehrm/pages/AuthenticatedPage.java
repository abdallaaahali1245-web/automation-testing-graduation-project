package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;

/** Base for every page shown after login: header title and left sidebar menu. */
public abstract class AuthenticatedPage extends BasePage {

    private static final By HEADER_TITLE = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");
    private static final By SIDEBAR_ITEM_NAMES = By.cssSelector(".oxd-main-menu-item .oxd-main-menu-item--name");

    private static By menuItem(String name) {
        return By.xpath("//a[contains(@class,'oxd-main-menu-item')][.//span[normalize-space()='" + name + "']]");
    }

    @Step("Open sidebar menu: {name}")
    protected void openSidebarMenu(String name) {
        click(menuItem(name));
    }

    @Step("Read the page header title")
    public String getHeaderTitle() {
        return textOf(HEADER_TITLE);
    }

    public boolean isHeaderDisplayed(String expectedTitle) {
        return isDisplayed(HEADER_TITLE) && getHeaderTitle().equalsIgnoreCase(expectedTitle);
    }

    @Step("Read all sidebar menu names")
    public List<String> getSidebarMenuNames() {
        return textsOf(SIDEBAR_ITEM_NAMES);
    }
}
