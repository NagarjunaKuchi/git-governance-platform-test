package com.example.shop;

/** TaxCalculator. */
public final class TaxCalculator {

    private TaxCalculator() {
    }

    public static int taxOn(int rupees, int percent) {
        return rupees * percent / 100;
    }
}
