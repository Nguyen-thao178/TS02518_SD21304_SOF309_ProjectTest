package com.demo.success.selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ShopPage {
    protected final WebDriver driver;
    private final String baseUrl = System.getProperty("shop.url", "http://localhost:8080");

    public ShopPage(WebDriver driver) { this.driver = driver; }

    protected void open(String path) { driver.get(baseUrl + path); }

    protected WebElement visible(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(8))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void fill(String id, String text) {
        WebElement input = visible(By.id(id));
        input.clear();
        input.sendKeys(text);
    }

    protected void click(String id) { clickAndWaitForPage(visible(By.id(id))); }

    protected void clickAndWaitForPage(WebElement control) {
        WebElement previousDocument = driver.findElement(By.tagName("html"));
        control.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        wait.until(ExpectedConditions.stalenessOf(previousDocument));
        wait.until(browser -> !"loading".equals(
                ((JavascriptExecutor) browser).executeScript("return document.readyState")));
    }

    public String error() { return visible(By.id("error-msg")).getText(); }

    public String success() { return visible(By.id("success-msg")).getText(); }

    public String path() { return java.net.URI.create(driver.getCurrentUrl()).getPath(); }

    public void waitForPath(String expectedPath) {
        new WebDriverWait(driver, Duration.ofSeconds(8))
                .withMessage("Expected browser path " + expectedPath)
                .until(browser -> path().equals(expectedPath));
    }
}
