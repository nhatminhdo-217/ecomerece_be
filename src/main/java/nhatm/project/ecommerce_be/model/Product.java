package nhatm.project.ecommerce_be.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

@Entity
public class Product extends BaseEntity {

    @Id
    private String id; //P0001
    private String name;
    private String description;
    @ManyToMany
    @JoinTable(
            name = "product_category",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "product")
    private List<ProductSku> skus;
}
