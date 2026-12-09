package com.demo.success.selenium.tests;

import com.demo.success.selenium.pages.*;
import org.testng.annotations.*;
import static org.testng.Assert.*;

public class AuthSeleniumTest extends BrowserTestSupport {
    @Test(groups = {"smoke", "regression"})
    public void se01_register() {
        String username = uniqueKey();
        RegisterPage register = new RegisterPage(driver);
        register.open();
        register.submit(username, username + "@example.com", "Pass01", "Pass01");
        LoginPage login = new LoginPage(driver);
        assertEquals(login.path(), "/login");
        assertTrue(login.success().contains("Dang ky thanh cong"));
        login.submit(username, "Pass01");
        assertTrue(new ProductsPage(driver).welcome().contains(username));
    }

    @DataProvider
    public Object[][] invalidRegistrations() {
        return new Object[][]{
            {"bad", "new@example.com", "Pass01", "Username phai"},
            {"valid_user", "bad-email", "Pass01", "Email khong dung"},
            {"valid_user", "new@example.com", "Pass02", "Xac nhan mat khau"}
        };
    }

    @Test(groups = "regression", dataProvider = "invalidRegistrations")
    public void se02_rejectInvalidRegistration(String username, String email, String confirmation, String error) {
        RegisterPage register = new RegisterPage(driver);
        register.open();
        register.submit(username, email, "Pass01", confirmation);
        assertEquals(register.path(), "/register");
        assertTrue(register.error().contains(error));
    }

    @Test(groups = {"smoke", "regression"})
    public void se03_login() {
        ProductsPage products = loginAsAdmin();
        assertEquals(products.path(), "/products");
        assertTrue(products.welcome().contains("admin"));
    }

    @DataProvider
    public Object[][] rejectedCredentials() {
        return new Object[][]{
            {"admin", "wrong", "Mat khau khong chinh xac"},
            {"lockeduser", "Lock@123", "Tai khoan da bi khoa"}
        };
    }

    @Test(groups = "regression", dataProvider = "rejectedCredentials")
    public void se04_rejectLogin(String username, String password, String error) {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.submit(username, password);
        assertEquals(login.path(), "/login");
        assertEquals(login.error(), error);
    }

    @Test(groups = "regression", dependsOnMethods = "se03_login")
    public void se05_logoutAndProtectProducts() {
        ProductsPage products = loginAsAdmin();
        products.logout();
        assertEquals(products.path(), "/login");
        products.open();
        assertEquals(products.path(), "/login");
    }
}
