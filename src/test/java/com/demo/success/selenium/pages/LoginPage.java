package com.demo.success.selenium.pages;

import org.openqa.selenium.*;

public class LoginPage extends ShopPage {
    public LoginPage(WebDriver driver) { super(driver); }

    public void open() { open("/login"); }

    public void submit(String username, String password) {
        fill("username", username);
        fill("password", password);
        click("btn-login");
    }
}
