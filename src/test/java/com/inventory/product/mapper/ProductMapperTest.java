
package com.inventory.product.mapper;

import com.inventory.product.dto.ProductRequestDTO;
import com.inventory.product.dto.ProductResponseDTO;
import com.inventory.product.entity.Product;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductMapperTest {

    private final ProductMapper mapper =
            new ProductMapper();

    @Test
    void testToEntity() {

        ProductRequestDTO dto = new ProductRequestDTO();

        dto.setName("Laptop");
        dto.setQuantity(15);
        dto.setPrice(750.0);
        dto.setCategory("Electronics");

        Product result = mapper.toEntity(dto);

        assertEquals("Laptop", result.getName());
        assertEquals(15, result.getQuantity());
        assertEquals(750.0, result.getPrice(), 0.001);
        assertEquals("Electronics", result.getCategory());
        assertNull(result.getId());
    }

    @Test
    void testToDTO() {

        Product product = new Product(
                "Laptop",
                15,
                750.0,
                "Electronics"
        );

        product.setId(1L);

        ProductResponseDTO result = mapper.toDTO(product);

        assertEquals(1L, result.getId().longValue());
        assertEquals("Laptop", result.getName());

        assertEquals(
                11250.0,
                result.getInventoryValue(),
                0.001
        );
    }
}
