package com.example.backend.dto.cart;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemDto {
    private Long cartItemId;
    private Long itemId;
    private String title;
    private BigDecimal price; // 가격
    private BigDecimal discountPercent; // 할인율
    private int quantity; // 수량
    private String image;
    private String color;
    private String size;
    private BigDecimal lineTotal; // 합계
}
