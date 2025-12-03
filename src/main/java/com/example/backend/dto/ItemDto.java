package com.example.backend.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemDto {
    private Long itemId;
    private String title;
    private BigDecimal price;
    private BigDecimal discountPercent;
    private String color;
    private String size;
    private String image;
    private String brand;
    private Integer stock;
}
