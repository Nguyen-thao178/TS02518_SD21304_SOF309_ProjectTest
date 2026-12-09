package com.demo.success.selenium.pages;

import org.openqa.selenium.*;

public class RegisterPage extends ShopPage {
    public RegisterPage(WebDriver driver) { super(driver); }

    public void open() { open("/register"); }

    public void submit(String username, String email, String password, String confirmation) {
        fill("username", username);
        fill("email", email);
        fill("password", password);
        fill("confirmPassword", confirmation);
        click("btn-register");
    }
}
