package com.demo.success.selenium.tests;

import com.demo.success.selenium.pages.*;
import org.testng.annotations.*;
import static org.testng.Assert.*;

public class ProductsSeleniumTest extends BrowserTestSupport {
    @Test(groups = {"smoke", "regression"})
    public void se06_create() {
        ProductsPage products = loginAsAdmin();
        String code = uniqueKey().toUpperCase(java.util.Locale.ROOT);
        products.save(code, "New widget");
        assertEquals(products.productName(code), "New widget");
        assertTrue(products.success().contains("Them san pham"));
        screenshot("se06-create");
    }

    @Test(groups = "regression")
    public void se07_searchByCode() {
        ProductsPage products = loginAsAdmin();
        products.search("sp001");
        assertEquals(products.resultCount(), 1);
        assertTrue(products.hasProduct("SP001"));
    }

    @Test(groups = "regression")
    public void se08_delete() {
        ProductsPage products = loginAsAdmin();
        String code = uniqueKey().toUpperCase(java.util.Locale.ROOT);
        products.save(code, "Temporary widget");
        assertTrue(products.hasProduct(code));
        products.delete(code);
        assertFalse(products.hasProduct(code));
        assertTrue(products.success().contains("Xoa san pham"));
    }

    @Test(groups = "regression")
    public void se09_openEditForm() {
        ProductsPage products = loginAsAdmin();
        products.edit("SP001");
        assertEquals(products.formCode(), "SP001");
    }

    @Test(groups = "regression")
    public void se10_duplicateCode() {
        ProductsPage products = loginAsAdmin();
        products.save("SP001", "Duplicate widget");
        assertTrue(products.error().contains("Ma san pham da ton tai"));
    }
}
