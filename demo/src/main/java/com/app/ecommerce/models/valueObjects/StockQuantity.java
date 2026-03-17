package com.app.ecommerce.models.valueObjects;

public class StockQuantity {
    private Integer _quantity;

    public StockQuantity(Integer quantity) {
        if (!isValidQuantity(quantity)) {
            throw new IllegalArgumentException("Stock quantity must be non-negative");
        }
        _quantity = quantity;
    }

    private boolean isValidQuantity(Integer quantity) {
        return quantity != null && quantity >= 0;
    }

    public Integer getStockQuantity() {
        return _quantity;
    }
}
