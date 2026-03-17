package com.app.ecommerce.controllers;

import com.app.ecommerce.dtos.CartRequestDTO;
import com.app.ecommerce.dtos.CartResponseDTO;
import com.app.ecommerce.services.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader(value = "X-User-Id") Long userId,
            @RequestBody CartRequestDTO cartRequestDTO
    ) {
        boolean added = cartService.addToCart(userId, cartRequestDTO);
        if (!added) {
            return ResponseEntity.badRequest().body("Failed to add item to cart");
        }
        return ResponseEntity.ok("Item added to cart");
    }

    @GetMapping
    public ResponseEntity<List<CartResponseDTO>> getCart(
            @RequestHeader(value = "X-User-Id") Long userId
    ) {
        var cartItems = cartService.getCartByUserId(userId);
        if (cartItems.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        var cartResponse = cartItems.stream().map(cartItem -> {
            var cartResponseDTO = new CartResponseDTO();
            cartResponseDTO.setProduct(cartItem.getProduct());
            cartResponseDTO.setUser(cartItem.getUser());
            return cartResponseDTO;
        }).toList();

        return ResponseEntity.ok(cartResponse);
    }

    @DeleteMapping("products/{productId}")
    public ResponseEntity<Void> deleteProductFromCart(
            @RequestHeader(value = "X-User-Id") Long userId,
            @PathVariable Long productId
    ) {
        boolean deleted = cartService.deleteProductFromCart(userId, productId);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }
}
