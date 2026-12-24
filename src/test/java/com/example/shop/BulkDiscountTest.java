package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BulkDiscountTest {

    @Test
    void works() {
        assertEquals(5, BulkDiscount.percentFor(10));
    }
}
