package com.example.backend.repository.cart;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.cart.Cart;
import com.example.backend.entity.user.User;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);

    Optional<Cart> findByUserId(Long userid);

    boolean existsByUserUserid(Long userid);
}
