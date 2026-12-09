package com.demo.success.junit;

import com.demo.repository.DataStore;
import com.demo.service.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class DataStoreAndModelTest {
    @BeforeEach
    void reset() { DataStore.getInstance().reset(); }

    @Test
    void ju15_dataStoreResetRestoresSeed() {
        var store = DataStore.getInstance();
        assertTrue(store.deleteProductById(1));
        store.reset();
        assertEquals(4, store.getProducts().size());
        assertTrue(store.findProductById(1).isPresent());
        assertTrue(store.findUserByUsername(" AdMiN ").isPresent());
    }

    @Test
    void ju16_productModelRoundTrip() {
        var product = new com.demo.model.Product();
        product.setId(2);
        product.setCode("CODE");
        product.setName("Widget");
        product.setPrice(2000);
        product.setQuantity(3);
        product.setCategory("Tools");
        assertEquals(java.util.List.of(2, "CODE", "Widget", 2000.0, 3, "Tools"),
                java.util.List.of(product.getId(), product.getCode(), product.getName(),
                        product.getPrice(), product.getQuantity(), product.getCategory()));
    }

    @Test
    void ju17_userModelRoundTrip() {
        var user = new com.demo.model.User();
        user.setId(3);
        user.setUsername("tester");
        user.setPassword("Pass01");
        user.setEmail("qa@example.com");
        user.setRole("USER");
        user.setActive(true);
        assertEquals(java.util.List.of(3, "tester", "Pass01", "qa@example.com", "USER", true),
                java.util.List.of(user.getId(), user.getUsername(), user.getPassword(),
                        user.getEmail(), user.getRole(), user.isActive()));
    }
}
