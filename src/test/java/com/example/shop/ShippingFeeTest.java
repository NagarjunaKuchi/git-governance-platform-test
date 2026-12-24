package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ShippingFeeTest {

    @Test
    void works() {
        assertEquals(0, ShippingFee.rupeesFor(500));
    }
}
