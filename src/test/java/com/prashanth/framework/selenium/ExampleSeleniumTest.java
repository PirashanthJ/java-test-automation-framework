package com.prashanth.framework.selenium;

import com.prashanth.framework.config.TestConfig;
import com.prashanth.framework.core.SeleniumBaseTest;
import com.prashanth.framework.pages.ExamplePage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

@Tag("selenium")
class ExampleSeleniumTest extends SeleniumBaseTest {

    @Test
    void shouldLoadExamplePage() {
        ExamplePage examplePage = new ExamplePage(driver);

        examplePage.open(TestConfig.baseUrl());

        assertFalse(examplePage.headingText().isBlank(), "Expected heading text to be visible");
    }
}
