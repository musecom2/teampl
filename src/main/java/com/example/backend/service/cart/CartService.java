package com.example.backend.service.cart;

import com.example.backend.entity.cart.Cart;

public interface CartService {
    // 유저 장바구니 조회 (없으면 생성까지)
    Cart getOrCreateCart(Long userId);

    // 장바구니에 상품 추가
    void addItem(Long userId, Long itemId, int quantity);

    // 장바구니 아이템 수량 변경
    void updateItemQuantity(Long userId, Long cartItemId, int quantity);

    // 장바구니에서 아이템 제거
    void removeItem(Long userId, Long cartItemId);

    // 장바구니 비우기
    void clearCart(Long userId);

    // 유저 장바구니에 담긴 총 상품 수량
    long getCartItemCount(Long userId);
}
