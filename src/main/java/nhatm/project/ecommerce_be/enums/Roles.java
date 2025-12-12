package nhatm.project.ecommerce_be.enums;

import lombok.Getter;

@Getter
public enum Roles {
    ADMIN(1),
    USER(2)
    ;

    private final int value;

    Roles(int value) {
        this.value = value;
    }

    public static Roles fromValue(int value) {
        for (Roles role : Roles.values()) {
            if (role.getValue() == value) {
                return role;
            }
        }
        throw new IllegalArgumentException("Invalid role value: " + value);
    }
}
