package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CouponCheckTest {

    @Test
    void works() {
        assertEquals(true, CouponCheck.isMissing(""));
    }
}
