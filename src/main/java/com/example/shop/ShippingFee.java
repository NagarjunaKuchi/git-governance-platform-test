package com.example.shop;

/** ShippingFee. */
public final class ShippingFee {

    private ShippingFee() {
    }

    public static int rupeesFor(int orderRupees) {
        return orderRupees >= 500 ? 0 : 40;
    }
}
