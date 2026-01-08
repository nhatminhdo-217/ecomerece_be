package nhatm.project.ecommerce_be.model;

import jakarta.persistence.*;
import lombok.*;
import nhatm.project.ecommerce_be.enums.Categories;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category extends BaseEntity{

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Categories name;
}
