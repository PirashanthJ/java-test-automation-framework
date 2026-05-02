package com.prashanth.framework.bdd.steps;

import com.microsoft.playwright.*;
import com.prashanth.framework.config.TestConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ExampleSteps {
    private Playwright playwright;
    private Browser browser;
    private Page page;

    @Before
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(TestConfig.headless())
        );
        page = browser.newPage();
    }

    @Given("I open the example website")
    public void iOpenTheExampleWebsite() {
        page.navigate(TestConfig.baseUrl());
    }

    @Then("the page heading should be visible")
    public void thePageHeadingShouldBeVisible() {
        assertThat(page.locator("h1")).isVisible();
    }

    @After
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }
    }
}
