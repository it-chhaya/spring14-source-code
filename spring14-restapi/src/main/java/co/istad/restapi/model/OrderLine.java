package co.istad.restapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "order_lines")
@IdClass(OrderId.class)
public class OrderLine {
    @Id
    private Integer id;
    @Id
    @ManyToOne
    private Order order;
    @ManyToOne
    private Product product;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalPrice;

    // Dara
    // Line 1 -> 1
    // Line 2 -> 2

    // Tola
    // Line 1 -> 1
    // Line 2 -> 2
}
