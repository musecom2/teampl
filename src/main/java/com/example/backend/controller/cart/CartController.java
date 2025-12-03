package com.example.backend.controller.cart;

import com.example.backend.dto.cart.CartDto;
import com.example.backend.service.cart.CartService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // 필요하면 나중에 특정 도메인으로 제한
public class CartController {

    private final CartService cartService;

    /**
     * 장바구니 조회
     * GET /api/cart/{userId}
     */
    @GetMapping("/{userId}")
    public CartDto getCart(@PathVariable Long userId) {
        return cartService.getCart(userId);
    }

    /**
     * 장바구니에 상품 추가
     * POST /api/cart/add
     * {
     * "userId": 1,
     * "itemId": 3,
     * "quantity": 2
     * }
     */
    @PostMapping("/add")
    public CartDto addToCart(@RequestBody AddCartRequest request) {
        return cartService.addToCart(request.getUserId(), request.getItemId(), request.getQuantity());
    }

    /**
     * 장바구니 항목 삭제
     * DELETE /api/cart/{userId}/item/{cartItemId}
     */
    @DeleteMapping("/{userId}/item/{cartItemId}")
    public CartDto removeCartItem(@PathVariable Long userId,
            @PathVariable Long cartItemId) {
        return cartService.removeCartItem(userId, cartItemId);
    }

    /**
     * 장바구니 비우기
     * DELETE /api/cart/{userId}/clear
     */
    @DeleteMapping("/{userId}/clear")
    public void clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
    }

    // ===== 요청 바디용 DTO =====
    @Getter
    @Setter
    public static class AddCartRequest {
        private Long userId;
        private Long itemId;
        private int quantity;
    }
}