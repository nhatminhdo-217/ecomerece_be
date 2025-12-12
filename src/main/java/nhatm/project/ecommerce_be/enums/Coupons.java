package nhatm.project.ecommerce_be.enums;

import lombok.Getter;

@Getter
public enum Coupons {
    PERCENTAGE_DISCOUNT(1),
    FIXED_AMOUNT_DISCOUNT(2),
    FREE_SHIPPING(3)
    ;

    private final int value;

    Coupons(int value) {
        this.value = value;
    }

    public static Coupons fromValue(int value) {
        for (Coupons coupon : Coupons.values()) {
            if (coupon.getValue() == value) {
                return coupon;
            }
        }
        throw new IllegalArgumentException("Invalid coupon value: " + value);
    }
}
