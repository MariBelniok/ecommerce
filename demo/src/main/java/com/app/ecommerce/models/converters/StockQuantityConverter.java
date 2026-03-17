package com.app.ecommerce.models.converters;

import com.app.ecommerce.models.valueObjects.StockQuantity;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StockQuantityConverter implements AttributeConverter<StockQuantity, Integer> {
    @Override
    public Integer convertToDatabaseColumn(StockQuantity stockQuantity) {
        return stockQuantity != null ? stockQuantity.getStockQuantity() : null;
    }

    @Override
    public StockQuantity convertToEntityAttribute(Integer dbData) {
        return dbData != null ? new StockQuantity(dbData) : null;
    }
}
