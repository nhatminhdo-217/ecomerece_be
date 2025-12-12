package nhatm.project.ecommerce_be.model;

import jakarta.persistence.*;
import nhatm.project.ecommerce_be.enums.ProductType;

@Entity
public class ProductAttribute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ProductType type;

    @Column(nullable = false)
    private String value;
}
