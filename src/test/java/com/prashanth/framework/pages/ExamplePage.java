package com.prashanth.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ExamplePage {
    private final WebDriver driver;

    private final By heading = By.cssSelector("h1");

    public ExamplePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    public String headingText() {
        return driver.findElement(heading).getText();
    }
}
