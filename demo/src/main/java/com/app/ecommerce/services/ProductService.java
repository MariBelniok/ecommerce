package com.app.ecommerce.services;

import com.app.ecommerce.dtos.ProductRequestDTO;
import com.app.ecommerce.dtos.ProductResponseDTO;
import com.app.ecommerce.exceptions.ResourceNotFoundException;
import com.app.ecommerce.models.Product;
import com.app.ecommerce.models.valueObjects.StockQuantity;
import com.app.ecommerce.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponseDTO createProduct(
            ProductRequestDTO productRequestDTO
    ) {
        var product = new Product();
        updateProductFromRequest(product, productRequestDTO);
        return mapToDTO(productRepository.save(product));
    }

    private void updateProductFromRequest(Product product, ProductRequestDTO productRequestDTO) {
        var stockQuantity = new StockQuantity(productRequestDTO.getStockQuantity());
        product.setName(productRequestDTO.getName());
        product.setDescription(productRequestDTO.getDescription());
        product.setPrice(productRequestDTO.getPrice());
        product.setStockQuantity(stockQuantity);
        product.setCategory(String.valueOf(productRequestDTO.getCategory()));
    }

    private ProductResponseDTO mapToDTO(Product product) {
        var productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setId(product.getId());
        productResponseDTO.setName(product.getName());
        productResponseDTO.setDescription(product.getDescription());
        productResponseDTO.setPrice(product.getPrice());
        productResponseDTO.setStockQuantity(product.getStockQuantity().getStockQuantity());
        productResponseDTO.setCategory(product.getCategory());
        productResponseDTO.setActive(product.getActive());
        return productResponseDTO;
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        updateProductFromRequest(product, productRequestDTO);
        return mapToDTO(productRepository.save(product));
    }

    public ProductResponseDTO getProductById(Long id) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return mapToDTO(product);
    }

    public List<ProductResponseDTO> getProducts() {
        return productRepository.findByActiveTrue().stream()
                .map(this::mapToDTO)
                .toList();
    }

    public List<ProductResponseDTO> searchProducts(String keyword) {
        return productRepository.searchProduct(keyword).stream()
                .map(this::mapToDTO)
                .toList();
    }

    public void deleteProduct(Long id) {
        var product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        productRepository.delete(product);
    }
}
