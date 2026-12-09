package com.demo.success.selenium.pages;

import org.openqa.selenium.*;

public class ProductsPage extends ShopPage {
    public ProductsPage(WebDriver driver) { super(driver); }

    public void open() { open("/products"); }

    public String welcome() { return visible(By.id("welcome-user")).getText(); }

    public void save(String code, String name) {
        fill("product-code", code);
        fill("product-name", name);
        fill("product-price", "2000");
        fill("product-quantity", "1");
        fill("product-category", "Test");
        click("btn-save");
    }

    public void search(String term) {
        fill("search-input", term);
        click("btn-search");
    }

    private By rowFor(String code) { return By.cssSelector("tr[data-product-code='" + code + "']"); }

    public boolean hasProduct(String code) { return !driver.findElements(rowFor(code)).isEmpty(); }

    public String productName(String code) {
        return visible(rowFor(code)).findElements(By.tagName("td")).get(2).getText();
    }

    public int resultCount() { return driver.findElements(By.cssSelector("#product-table tbody tr")).size(); }

    public void edit(String code) {
        clickAndWaitForNavigation(visible(rowFor(code)).findElement(By.cssSelector(".btn-edit")));
    }

    public void delete(String code) {
        clickAndWaitForNavigation(visible(rowFor(code)).findElement(By.cssSelector(".btn-delete")));
    }

    public String formCode() {
        return visible(By.id("product-code")).getDomProperty("value");
    }

    public void logout() { click("btn-logout"); }
}
