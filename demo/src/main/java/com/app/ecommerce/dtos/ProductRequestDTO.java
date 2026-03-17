package com.app.ecommerce.dtos;

import com.app.ecommerce.enums.ProductCategory;
import lombok.Data;

@Data
public class ProductRequestDTO {
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private ProductCategory category;
}
