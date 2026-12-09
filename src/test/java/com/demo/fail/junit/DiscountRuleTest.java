package com.demo.fail.junit;

import com.demo.repository.DataStore;
import com.demo.service.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class DiscountRuleTest {
    private final DiscountService discount = new DiscountService();

    @ParameterizedTest
    @ValueSource(strings = {"SALE10", "VIP50K"})
    void ju14_couponThresholdUsesAfterBulk(String coupon) {
        assertEquals(475000, discount.calculateFinalPrice(100000, 5, coupon), 0.01);
    }
}
