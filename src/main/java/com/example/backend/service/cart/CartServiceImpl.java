package com.example.backend.service.cart;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.cart.Cart;
import com.example.backend.entity.cart.CartItem;
import com.example.backend.entity.item.Item;
import com.example.backend.entity.user.User;
import com.example.backend.repository.item.ItemRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.repository.cart.CartItemRepository;
import com.example.backend.repository.cart.CartRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ItemRepository itemRepository;

    /**
     * userId 기준으로 장바구니 조회.
     * 없으면 새로 만들고 저장한 뒤 반환.
     */
    @Override
    public Cart getOrCreateCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. id=" + userId));

        return cartRepository.findByUser(user)
                .orElseGet(() -> cartRepository.save(new Cart(user)));
    }

    /**
     * 장바구니에 상품 추가.
     * - 기존에 같은 item이 있으면 수량만 증가시키도록 바꿀 수도 있음(지금은 항상 새로 추가).
     */
    @Override
    public void addItem(Long userId, Long itemId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("수량은 1 이상이어야 합니다.");
        }

        Cart cart = getOrCreateCart(userId);

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 상품입니다. id=" + itemId));

        // 기존에 같은 상품 있는지 확인하고 싶다면 여기서 찾는 로직 추가 가능
        // Optional<CartItem> existing = cart.getCartItemList().stream()
        // .filter(ci -> ci.getItem().getId().equals(itemId))
        // .findFirst();

        CartItem cartItem = new CartItem(cart, item, quantity);
        cart.addCartItem(cartItem); // 연관관계 편의 메서드
        cartItemRepository.save(cartItem);
    }

    /**
     * 장바구니 아이템 수량 변경
     */
    @Override
    public void updateItemQuantity(Long userId, Long cartItemId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("수량은 1 이상이어야 합니다.");
        }

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 장바구니 항목입니다. id=" + cartItemId));

        // 보안상: 로그인한 유저의 장바구니인지 검증
        if (!cartItem.getCart().getUser().getUserId().equals(userId)) {
            throw new IllegalArgumentException("해당 장바구니 항목에 대한 권한이 없습니다.");
        }

        cartItem.changeQuantity(quantity);
    }

    /**
     * 장바구니에서 특정 아이템 제거
     */
    @Override
    public void removeItem(Long userId, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 장바구니 항목입니다. id=" + cartItemId));

        if (!cartItem.getCart().getUser().getUserId().equals(userId)) {
            throw new IllegalArgumentException("해당 장바구니 항목에 대한 권한이 없습니다.");
        }

        Cart cart = cartItem.getCart();
        cart.removeCartItem(cartItem); // 연관관계 편의 메서드
        cartItemRepository.delete(cartItem);
    }

    /**
     * 유저 장바구니 전체 비우기
     */
    @Override
    public void clearCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        cart.getCartItemList().clear(); // orphanRemoval = true 이면 CartItem도 삭제됨
        // 또는 cartItemRepository.deleteByCartId(cart.getId()); 이런 메서드 만들어도 됨
    }

    /**
     * 유저 장바구니에 담긴 CartItem 개수
     */
    @Override
    @Transactional(readOnly = true)
    public long getCartItemCount(Long userId) {
        return cartItemRepository.countCartItemsByUserId(userId);
        // 또는 derived query: cartItemRepository.countByCartUserUserId(userId);
    }
}