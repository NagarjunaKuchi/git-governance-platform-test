package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxCalculatorTest {

    @Test
    void works() {
        assertEquals(18, TaxCalculator.taxOn(100, 18));
    }
}
