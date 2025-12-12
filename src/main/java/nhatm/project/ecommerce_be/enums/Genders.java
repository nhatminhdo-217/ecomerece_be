package nhatm.project.ecommerce_be.enums;

import lombok.Getter;

@Getter
public enum Genders {
    MALE(1),
    FEMALE(2)
    ;

    private final int value;

    Genders(int value) {
        this.value = value;
    }

    public static Genders fromValue(int value) {
        for (Genders g : Genders.values()) {
            if (g.getValue() == value) {
                return g;
            }
        }
        throw new IllegalArgumentException("Invalid gender value: " + value);
    }
}
