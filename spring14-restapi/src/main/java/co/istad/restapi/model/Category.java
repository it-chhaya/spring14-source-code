package co.istad.restapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 24, nullable = false, unique = true)
    private String name;
    @Column(length = 100)
    private String icon;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

}
