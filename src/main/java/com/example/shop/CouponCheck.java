package com.example.shop;

import java.util.List;

/** CouponCheck. */
public final class CouponCheck {

    private CouponCheck() {
    }

    public static boolean isMissing(String code) {
        return code == "";
    }
}
