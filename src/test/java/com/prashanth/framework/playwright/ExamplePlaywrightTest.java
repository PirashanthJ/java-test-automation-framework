package com.prashanth.framework.playwright;

import com.prashanth.framework.config.TestConfig;
import com.prashanth.framework.core.PlaywrightBaseTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Tag("playwright")
class ExamplePlaywrightTest extends PlaywrightBaseTest {

    @Test
    void shouldLoadExamplePage() {
        page.navigate(TestConfig.baseUrl());

        assertThat(page.locator("h1")).isVisible();
    }
}
