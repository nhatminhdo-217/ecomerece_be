package nhatm.project.ecommerce_be.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class ProductSku {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "size_id")
    private ProductAttribute size;

    @ManyToOne
    @JoinColumn(name = "color_id")
    private ProductAttribute color;

    private String imgUrl;

    private BigDecimal price;

    private Integer quantity;


}
