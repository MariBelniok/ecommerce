package com.app.ecommerce.models;

import com.app.ecommerce.models.converters.StockQuantityConverter;
import com.app.ecommerce.models.valueObjects.StockQuantity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
    private Boolean active = true;

    @Convert(converter = StockQuantityConverter.class)
    private StockQuantity stockQuantity;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
