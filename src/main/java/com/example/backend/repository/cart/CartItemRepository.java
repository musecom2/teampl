package com.example.backend.repository.cart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.backend.entity.cart.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // 특정 userId의 CartItem 개수
    @Query("""
                SELECT COUNT(ci)
                FROM CartItem ci
                WHERE ci.cart.user.userId = :userId
            """)
    long countCartItemsByUserId(Long userId);
}
