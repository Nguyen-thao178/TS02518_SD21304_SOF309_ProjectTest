package com.demo.fail.selenium.tests;

import com.demo.success.selenium.pages.*;
import com.demo.success.selenium.tests.BrowserTestSupport;
import org.testng.annotations.*;
import static org.testng.Assert.*;

public class ProductUpdateSeleniumTest extends BrowserTestSupport {
    @Test(groups = "regression")
    public void se11_updateKeepsCode() {
        ProductsPage products = loginAsAdmin();
        String code = uniqueKey().toUpperCase(java.util.Locale.ROOT);
        products.save(code, "Original widget");
        assertEquals(products.productName(code), "Original widget");
        products.edit(code);
        products.save(code, "Updated widget");
        assertEquals(products.productName(code), "Updated widget");
    }
}
