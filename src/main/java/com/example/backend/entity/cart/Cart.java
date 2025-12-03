package com.example.backend.entity.cart;

import java.util.ArrayList;
import java.util.List;

import com.example.backend.entity.user.User;
import com.example.backend.entity.utility.BaseEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;

@Entity
@Table(name = "cart")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cart extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    private Long id;

    // 어떤 회원의 장바구니인지
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // 장바구니 안에 담긴 개별 상품들
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> cartItemList = new ArrayList<>();

    // === 생성 메서드 ===
    public Cart(User user) {
        this.user = user;
    }

    // === 연관관계 편의 메서드 ===
    public void addCartItem(CartItem cartItem) {
        this.cartItemList.add(cartItem);
        cartItem.setCart(this);
    }

    public void removeCartItem(CartItem cartItem) {
        this.cartItemList.remove(cartItem);
        cartItem.setCart(null);
    }
}