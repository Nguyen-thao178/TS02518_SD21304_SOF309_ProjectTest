package com.demo.success.junit;

import com.demo.repository.DataStore;
import com.demo.service.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class DiscountServiceTest {
    private final DiscountService discount = new DiscountService();

    @ParameterizedTest
    @CsvSource({"4,400000", "5,475000", "9,855000", "10,900000"})
    void ju11_bulkBoundaries(int quantity, double expected) {
        assertEquals(expected, discount.calculateFinalPrice(100000, quantity, null), 0.01);
    }

    @ParameterizedTest
    @CsvSource({"499999,SALE10,499999", "500000,SALE10,450000",
        "500000,VIP50K,450000", "1200000,SALE10,1100000"})
    void ju12_couponBoundaries(double price, String coupon, double expected) {
        assertEquals(expected, discount.calculateFinalPrice(price, 1, coupon), 0.01);
    }

    @ParameterizedTest
    @CsvSource({"0,1,", "1000,0,", "1000,1,UNKNOWN"})
    void ju13_invalidDiscountInput(double price, int quantity, String coupon) {
        assertThrows(IllegalArgumentException.class, () -> discount.calculateFinalPrice(price, quantity, coupon));
    }
}
