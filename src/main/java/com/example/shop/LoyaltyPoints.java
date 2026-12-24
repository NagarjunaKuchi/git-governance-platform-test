package com.example.shop;

/** LoyaltyPoints. */
public final class LoyaltyPoints {

    private LoyaltyPoints() {
    }

    public static int pointsFor(int rupees) {
        return rupees / 10;
    }
}
