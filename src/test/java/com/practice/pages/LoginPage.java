package com.practice.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    private Locator usernameField() {
        return page.getByPlaceholder("Username");
    }

    private Locator passwordField() {
        return page.getByPlaceholder("Password");
    }

    private Locator loginButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
    }

    private Locator errorMessage() {
        return page.locator("[data-test='error']");
    }

    public void login(String username, String password) {
        usernameField().fill(username);
        passwordField().fill(password);
        loginButton().click();
    }

    public Locator getErrorMessage() {
        return errorMessage();
    }

}