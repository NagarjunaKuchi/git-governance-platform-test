package com.example.shop;

/** BulkDiscount. */
public final class BulkDiscount {

    private BulkDiscount() {
    }

    public static int percentFor(int items) {
        return items >= 10 ? 5 : 0;
    }
}
