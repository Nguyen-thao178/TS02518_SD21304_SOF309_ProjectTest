package com.demo.success.junit;

import com.demo.repository.DataStore;
import com.demo.service.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {
    private final ProductService products = new ProductService();

    @BeforeEach
    void reset() { DataStore.getInstance().reset(); }

    @ParameterizedTest
    @CsvSource({"3,0.01,0", "100,1000000000,10000"})
    void ju07_createAtLimits(int length, double price, int quantity) {
        var product = products.create(" ui001 ", "A".repeat(length), price, quantity, "Test");
        assertEquals("UI001", product.getCode());
        assertEquals(length, product.getName().length());
        assertEquals(price, product.getPrice());
        assertEquals(quantity, product.getQuantity());
        assertSame(product, products.findById(product.getId()).orElseThrow());
    }

    @ParameterizedTest
    @CsvSource({"sp001,3,1000,0,Test", ",3,1000,0,Test", "NEW,2,1000,0,Test",
        "NEW,101,1000,0,Test", "NEW,3,0,0,Test", "NEW,3,1000000001,0,Test",
        "NEW,3,1000,-1,Test", "NEW,3,1000,10001,Test", "NEW,3,1000,0,"})
    void ju08_rejectInvalidProduct(String code, int length, double price, int quantity, String category) {
        assertThrows(IllegalArgumentException.class,
                () -> products.create(code, "A".repeat(length), price, quantity, category));
        assertEquals(4, products.findAll().size());
    }

    @Test
    void ju09_updateKeepingOwnCode() {
        assertEquals("New name", products.update(1, "sp001", "New name", 1000, 0, "Test").getName());
        assertThrows(IllegalArgumentException.class,
                () -> products.update(1, "SP002", "Other name", 1000, 0, "Test"));
    }

    @Test
    void ju10_searchAndDelete() {
        var product = products.create("TEST", "Unique widget", 1000, 0, "Tools");
        for (String term : new String[]{"tEsT", "WiDgEt", "ToOlS"}) {
            assertTrue(products.search(term).contains(product));
        }
        assertEquals(5, products.search(" ").size());
        assertTrue(products.delete(product.getId()));
        assertFalse(products.delete(product.getId()));
        assertTrue(products.findById(product.getId()).isEmpty());
    }
}
