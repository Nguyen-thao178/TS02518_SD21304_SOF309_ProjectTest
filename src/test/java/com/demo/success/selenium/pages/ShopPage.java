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

    protected void click(String id) { clickAndWaitForNavigation(visible(By.id(id))); }

    protected void clickAndWaitForNavigation(WebElement control) {
        JavascriptExecutor script = (JavascriptExecutor) driver;
        script.executeScript("window.miniShopTestPreviousPage = true");
        control.click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(WebDriverException.class)
                .withMessage("Expected a new Mini Shop page after clicking the control")
                .until(browser -> Boolean.TRUE.equals(script.executeScript(
                        "return window.miniShopTestPreviousPage !== true && document.readyState !== 'loading'")));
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
