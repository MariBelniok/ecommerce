package com.app.ecommerce.dtos;

import com.app.ecommerce.models.Product;
import com.app.ecommerce.models.User;
import lombok.Data;

@Data
public class CartResponseDTO {
    private User user;
    private Product product;
    private Integer quantity;
}
