package com.demo.success.selenium.tests;

import com.demo.success.selenium.pages.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.edge.*;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BrowserTestSupport {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() {
        if ("edge".equals(System.getProperty("shop.browser", "chrome"))) {
            EdgeOptions options = new EdgeOptions();
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.addArguments("--headless=new", "--disable-dev-shm-usage", "--window-size=1440,1000");
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new", "--disable-dev-shm-usage", "--window-size=1440,1000");
            driver = new ChromeDriver(options);
        }
        driver.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(40));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver == null) {
            return;
        }
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                screenshot(result.getMethod().getMethodName());
            }
        } finally {
            driver.quit();
            driver = null;
        }
    }

    protected void screenshot(String label) {
        Path directory = Path.of(System.getProperty("shop.screenshots", "target/screenshots"));
        try {
            Files.createDirectories(directory);
            Files.write(directory.resolve(label + "-" + UUID.randomUUID() + ".png"),
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
        } catch (IOException | WebDriverException exception) {
            org.testng.Reporter.log("Screenshot unavailable: " + exception.getMessage(), true);
        }
    }

    protected ProductsPage loginAsAdmin() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.submit("admin", "Admin@123");
        ProductsPage products = new ProductsPage(driver);
        products.waitForPath("/products");
        return products;
    }

    protected String uniqueKey() {
        return "qa_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }
}
