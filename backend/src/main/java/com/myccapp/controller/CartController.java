package com.myccapp.controller;

import com.myccapp.model.CartItem;
import com.myccapp.service.CartService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<List<CartItem>> getCartItems(
            @RequestHeader(value = "X-Session-ID", defaultValue = "default") String sessionId) {
        return ResponseEntity.ok(cartService.getCartItems(sessionId));
    }

    @PostMapping
    public ResponseEntity<CartItem> addToCart(
            @RequestHeader(value = "X-Session-ID", defaultValue = "default") String sessionId,
            @RequestBody AddToCartRequest request) {
        return ResponseEntity.ok(cartService.addToCart(
                sessionId,
                request.getProductId(),
                request.getQuantity()));
    }

    @PutMapping("/{itemId}")
    public ResponseEntity<CartItem> updateCartItem(
            @PathVariable Long itemId,
            @RequestBody UpdateCartItemRequest request) {
        return ResponseEntity.ok(cartService.updateCartItem(itemId, request.getQuantity()));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> removeFromCart(@PathVariable Long itemId) {
        cartService.removeFromCart(itemId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(
            @RequestHeader(value = "X-Session-ID", defaultValue = "default") String sessionId) {
        cartService.clearCart(sessionId);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class AddToCartRequest {
        private Long productId;
        private Integer quantity = 1;
    }

    @Data
    public static class UpdateCartItemRequest {
        private Integer quantity;
    }
}
