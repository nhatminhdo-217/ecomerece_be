package nhatm.project.ecommerce_be.model;

import jakarta.persistence.*;
import lombok.*;
import nhatm.project.ecommerce_be.enums.Coupons;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Coupon extends BaseEntity {

    @Id
    private String id;

    @Column(name = "coupon_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private Coupons type;

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    private int uses;

    @Column(name = "usage_limit", nullable = false, columnDefinition = "INT DEFAULT 0")
    private int usageLimit;

    @Column(name = "max_user_uses", nullable = false, columnDefinition = "INT DEFAULT 0")
    private int maxUserUses; // Maximum uses per user

    @Column(nullable = false)
    private double value; // Discount value (percentage or fixed amount)

    @Column(name = "is_active", nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean active;

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_to", nullable = false)
    private LocalDate validTo;
}
