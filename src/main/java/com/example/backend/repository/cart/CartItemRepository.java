package com.example.backend.repository.cart;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.backend.entity.cart.Cart;
import com.example.backend.entity.cart.CartItem;
import com.example.backend.entity.item.Item;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // 특정 userId의 CartItem 개수
    @Query("""
                SELECT COUNT(ci)
                FROM CartItem ci
                WHERE ci.cart.user.id = :userId
            """)
    long countCartItemsByUserId(Long userId);

    List<CartItem> findByCart(Cart cart);

    List<CartItem> findByCartId(Long cartId);

    Optional<CartItem> findByCartAndItem(Cart cart, Item item);

    Optional<CartItem> findByCartIdAndItemId(Long cartId, Long itemId);
}
