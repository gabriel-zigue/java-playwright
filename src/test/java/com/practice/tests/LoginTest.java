package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.LoginPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test; 

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void setup() {
        page.navigate("/");
    }

    @Test
    public void standardUserCanLogIn() {
        
        LoginPage loginPage = new LoginPage(page);

        loginPage.login("standard_user", "secret_sauce");

        assertThat(page).hasURL("/inventory.html");
    }


}