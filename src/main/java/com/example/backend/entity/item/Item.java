package com.example.backend.entity.item;

import com.example.backend.entity.utility.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "item")
public class Item extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long id;

    @Column(length = 100, nullable = false)
    private String title;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(precision = 5, scale = 2)
    private BigDecimal discountPercent;

    @Column(length = 50)
    private String color;

    @Column(length = 50)
    private String size;

    @Column(length = 255)
    private String image;

    @Column(length = 50)
    private String brand;

    @Column(nullable = false)
    private int stock;
}