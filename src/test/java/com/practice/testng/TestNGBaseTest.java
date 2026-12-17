package com.practice.testng;

import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.nio.file.Paths;

/**
 * Shared setup for every test.
 * - One Browser per test class (expensive to start).
 * - A fresh BrowserContext + Page per test (cheap, fully isolated: no shared cookies/storage).
 *
 * Tweak with system properties:
 *   mvn test -Dheadless=false        -> watch the browser
 *   mvn test -Dbrowser=firefox       -> chromium | firefox | webkit
 *   mvn test -DslowMo=500            -> slow every action down by 500 ms
 *
 * alwaysRun = true makes setup run even when you filter by group (-Dgroups=smoke).
 */
public abstract class TestNGBaseTest {

    protected static final String BASE_URL = "https://www.saucedemo.com";

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeClass(alwaysRun = true)
    public void launchBrowser() {
        playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute("data-test");

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(Boolean.parseBoolean(System.getProperty("headless", "true")))
                .setSlowMo(Double.parseDouble(System.getProperty("slowMo", "0")));

        browser = switch (System.getProperty("browser", "chromium")) {
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            default -> playwright.chromium().launch(options);
        };
    }

    @BeforeMethod(alwaysRun = true)
    public void createContextAndPage() {
        context = browser.newContext(new Browser.NewContextOptions().setBaseURL(BASE_URL));
        // Record a trace for every test (saved in test-results/). Open one at https://trace.playwright.dev
        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true));
        page = context.newPage();
    }

    @AfterMethod(alwaysRun = true)
    public void closeContext(ITestResult result) {
        // The invocation number keeps data-provider runs of one test from overwriting each other
        String name = result.getTestClass().getRealClass().getSimpleName()
                + "-" + result.getMethod().getMethodName()
                + "-" + result.getMethod().getCurrentInvocationCount();
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("test-results", name + ".zip")));
        context.close();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        playwright.close();
    }
}
