package nhatm.project.ecommerce_be.model;

import jakarta.persistence.*;
import lombok.*;
import nhatm.project.ecommerce_be.enums.Roles;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Roles name;
}
