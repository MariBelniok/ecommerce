package com.app.ecommerce.services;

import com.app.ecommerce.dtos.CartRequestDTO;
import com.app.ecommerce.dtos.CartResponseDTO;
import com.app.ecommerce.models.CartItem;
import com.app.ecommerce.models.Product;
import com.app.ecommerce.models.User;
import com.app.ecommerce.repositories.CartItemRepository;
import com.app.ecommerce.repositories.ProductRepository;
import com.app.ecommerce.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public boolean addToCart(Long userId, CartRequestDTO cartRequest) {
        var productOpt = productRepository.findById(cartRequest.getProductId());
        if (productOpt.isEmpty()) {
            return false;
        }

        var product = productOpt.get();

        var userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return false;
        }

        var user = userOpt.get();
        var cartItem = cartItemRepository.findByUserAndProduct(user, product);

        if (Objects.nonNull(cartItem)) {
            updateExistingCartItem(cartItem, cartRequest);
        } else {
            cartItem = createNewCartItem(user, product, cartRequest);
        }
        cartItemRepository.save(cartItem);
        return true;
    }

    private CartItem createNewCartItem(User user, Product product, CartRequestDTO cartRequest) {
        var cartItem = new CartItem();
        cartItem.setUser(user);
        cartItem.setProduct(product);
        cartItem.setQuantity(cartRequest.getQuantity());
        updateCartItemPrice(cartItem, product);
        return cartItem;
    }

    private void updateExistingCartItem(CartItem cartItem, CartRequestDTO cartRequest) {
        cartItem.setQuantity(cartItem.getQuantity() + cartRequest.getQuantity());
        updateCartItemPrice(cartItem, cartItem.getProduct());
    }

    private void updateCartItemPrice(CartItem cartItem, Product product) {
        BigDecimal newPrice = BigDecimal.valueOf(cartItem.getQuantity() * product.getPrice());
        cartItem.setPrice(newPrice);
    }

    public List<CartItem> getCartByUserId(Long userId) {
        return userRepository.findById(userId)
                .map(cartItemRepository::findByUser)
                .orElse(List.of());
    }

    public boolean deleteProductFromCart(Long userId, Long productId) {
        var productOpt = productRepository.findById(productId);
        var userOpt = userRepository.findById(userId);

        if (userOpt.isPresent() && productOpt.isPresent()) {
            cartItemRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
            return true;
        }
        return false;
    }

    public void clearCart(Long userId) {
        userRepository.findById(userId)
                .ifPresent(cartItemRepository::deleteByUser);
    }
}
