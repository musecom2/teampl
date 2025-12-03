package com.example.backend.entity.cart;

import com.example.backend.entity.item.Item;
import com.example.backend.entity.utility.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "cart_item")
public class CartItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price; // snapshot 가격

    @Column(precision = 5, scale = 2)
    private BigDecimal discountPercent;

    @Column(name = "line_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal lineTotal;

    public void calculateLineTotal() {
        BigDecimal discountRate = (discountPercent == null)
                ? BigDecimal.ONE
                : BigDecimal.ONE.subtract(discountPercent.divide(BigDecimal.valueOf(100)));

        this.lineTotal = price.multiply(discountRate)
                .multiply(BigDecimal.valueOf(quantity));
    }
}