package com.practice.exercises;

import com.practice.testng.TestNGBaseTest;
import com.practice.pages.HomePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test; 

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTest extends TestNGBaseTest {

    @BeforeMethod
    public void setup() {
        page.navigate("/");
    }

    @Test
    public void DemoTest() {
        
        HomePage home = new HomePage(page);

        home.login("standard_user", "secret_sauce");

        assertThat(page).hasURL("/inventory.html");
    }


}