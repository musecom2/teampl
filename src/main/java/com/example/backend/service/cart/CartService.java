package com.example.backend.service.cart;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.dto.cart.CartDto;
import com.example.backend.dto.cart.CartItemDto;
import com.example.backend.entity.cart.Cart;
import com.example.backend.entity.cart.CartItem;
import com.example.backend.entity.item.Item;
import com.example.backend.entity.user.User;
import com.example.backend.repository.cart.CartItemRepository;
import com.example.backend.repository.cart.CartRepository;
import com.example.backend.repository.item.ItemRepository;
import com.example.backend.repository.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final UserRepository userRepository;
    private final ItemRepository itemRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    // 유저의 장바구니 조회 (없으면 생성)
    @Transactional(readOnly = true)
    public CartDto getCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        return toDto(cart);
    }

    // 장바구니에 상품 추가
    public CartDto addToCart(Long userId, Long itemId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("수량은 1 이상이어야 합니다.");
        }

        Cart cart = getOrCreateCart(userId);
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다. id=" + itemId));

        // 이미 해당 상품이 장바구니에 있으면 수량만 증가
        Optional<CartItem> existingOpt = cartItemRepository.findByCartAndItem(cart, item);

        CartItem cartItem;
        if (existingOpt.isPresent()) {
            cartItem = existingOpt.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        } else {
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setItem(item);
            cartItem.setQuantity(quantity);
            cart.getCartItems().add(cartItem);
        }

        // 가격/할인율 스냅샷 + 합계 계산
        cartItem.setPrice(item.getPrice());
        cartItem.setDiscountPercent(item.getDiscountPercent());
        cartItem.calculateLineTotal();

        // 저장
        cartRepository.save(cart);

        return toDto(cart);
    }

    // 장바구니 항목 삭제
    public CartDto removeCartItem(Long userId, Long cartItemId) {
        Cart cart = getOrCreateCart(userId);

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("장바구니 항목을 찾을 수 없습니다. id=" + cartItemId));

        // 해당 유저의 카트에 속한 항목인지 체크
        if (!cartItem.getCart().getId().equals(cart.getId())) {
            throw new IllegalArgumentException("해당 사용자의 장바구니 항목이 아닙니다.");
        }

        cart.getCartItems().remove(cartItem);
        cartItemRepository.delete(cartItem);

        return toDto(cart);
    }

    // 장바구니 비우기
    public void clearCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }

    // ===== 내부 편의 메서드 =====

    private Cart getOrCreateCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다. id=" + userId));

        return cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    private CartDto toDto(Cart cart) {
        CartDto dto = new CartDto();
        dto.setUserId(cart.getUser().getId());

        dto.setItems(
                cart.getCartItems().stream()
                        .map(this::toItemDto)
                        .collect(Collectors.toList()));

        BigDecimal total = dto.getItems().stream()
                .map(CartItemDto::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        dto.setTotalPrice(total);
        return dto;
    }

    private CartItemDto toItemDto(CartItem ci) {
        CartItemDto dto = new CartItemDto();
        dto.setCartItemId(ci.getId());
        dto.setItemId(ci.getItem().getId());
        dto.setTitle(ci.getItem().getTitle());
        dto.setImage(ci.getItem().getImage());
        dto.setColor(ci.getItem().getColor());
        dto.setSize(ci.getItem().getSize());
        dto.setPrice(ci.getPrice());
        dto.setDiscountPercent(ci.getDiscountPercent());
        dto.setQuantity(ci.getQuantity());
        dto.setLineTotal(ci.getLineTotal());
        return dto;
    }
}