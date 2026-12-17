
package com.inventory.product.mapper;

import com.inventory.product.dto.ProductRequestDTO;
import com.inventory.product.dto.ProductResponseDTO;
import com.inventory.product.entity.Product;

import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setPrice(dto.getPrice());
        product.setCategory(dto.getCategory());

        return product;
    }

    public ProductResponseDTO toDTO(Product product) {

        double inventoryValue =
                product.getQuantity() * product.getPrice();

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getQuantity(),
                product.getPrice(),
                product.getCategory(),
                inventoryValue
        );
    }
}
