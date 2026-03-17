package com.app.ecommerce.services;

import com.app.ecommerce.dtos.OrderItemDTO;
import com.app.ecommerce.dtos.OrderResponseDTO;
import com.app.ecommerce.enums.OrderStatus;
import com.app.ecommerce.models.CartItem;
import com.app.ecommerce.models.Order;
import com.app.ecommerce.models.OrderItem;
import com.app.ecommerce.models.User;
import com.app.ecommerce.repositories.OrderRepository;
import com.app.ecommerce.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponseDTO> createOrder(Long userId) {
        List<CartItem> cartItems = cartService.getCartByUserId(userId);
        if (cartItems.isEmpty()) {

        }

        var userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {

        }

        User user = userOpt.get();

        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItem> orderItems = getOrderItems(cartItems);
        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);

        cartService.clearCart(userId);

        return Optional.of(mapToOrderResponseDTO(savedOrder));
    }

    private OrderResponseDTO mapToOrderResponseDTO(Order savedOrder) {
        OrderResponseDTO responseDTO = new OrderResponseDTO();
        responseDTO.setId(savedOrder.getId());
        responseDTO.setTotalAmount(savedOrder.getTotalAmount());
        responseDTO.setStatus(savedOrder.getStatus());
        responseDTO.setCreatedAt(savedOrder.getCreatedAt());
        responseDTO.setItems(savedOrder.getItems().stream()
                .map(orderItem -> {
                    var itemDTO = new OrderItemDTO();
                    itemDTO.setId(orderItem.getId());
                    itemDTO.setProductId(orderItem.getProduct().getId());
                    itemDTO.setQuantity(orderItem.getQuantity());
                    itemDTO.setPrice(orderItem.getPrice());
                    itemDTO.setSubTotal(orderItem.getPrice().multiply(new BigDecimal(orderItem.getQuantity())));
                    return itemDTO;
                })
                .toList());
        return responseDTO;
    }

    private static List<OrderItem> getOrderItems(List<CartItem> cartItems) {
        return cartItems.stream()
                .map(cartItem -> {
                    OrderItem orderItem = new OrderItem();
                    orderItem.setProduct(cartItem.getProduct());
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setPrice(cartItem.getPrice());
                    return orderItem;
                })
                .toList();
    }
}
