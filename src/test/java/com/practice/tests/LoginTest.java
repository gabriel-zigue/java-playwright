package com.practice.tests;

import com.microsoft.playwright.assertions.LocatorAssertions;
import com.practice.base.BaseTest;
import com.practice.pages.InventoryPage;
import com.practice.pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test; 

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void setup() {
        loginPage = new LoginPage(page);
        inventoryPage = new InventoryPage(page);

        page.navigate("/");
    }

    @DataProvider(name="loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
            {"invalid_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service"},
            {"", "", "Epic sadface: Username is required"}
        };
    }

    @Test
    public void standardUserCanLogIn() {
        loginPage.login("standard_user", "secret_sauce");
        assertThat(inventoryPage.items()).hasCount(6);
        assertThat(page).hasURL("/inventory.html");
    }

    @Test
    public void lockedOutUserCannotLogIn() {
        loginPage.login("locked_out_user", "secret_sauce");
        assertThat(loginPage.getErrorMessage()).hasText("Epic sadface: Sorry, this user has been locked out.");
    }

    @Test
    public void performanceGlitchUserCanSeeProducts() {
        loginPage.login("performance_glitch_user", "secret_sauce");
        assertThat(inventoryPage.items()).hasCount(6, 
            new LocatorAssertions.HasCountOptions().setTimeout(15_000));
        assertThat(page).hasURL("/inventory.html");
    }

    @Test(dataProvider = "loginData")
    public void loginWithInvalidData(String username, String password, String errorMessage) {
        loginPage.login(username, password);
        assertThat(loginPage.getErrorMessage()).hasText(errorMessage);
    }

}