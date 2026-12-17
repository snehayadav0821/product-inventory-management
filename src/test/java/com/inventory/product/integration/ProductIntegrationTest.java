
package com.inventory.product.integration;

import com.inventory.product.entity.Product;
import com.inventory.product.service.ProductService;
import com.inventory.product.repository.ProductRepository;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProductIntegrationTest {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repository;

    @Test
    void testSaveAndRetrieveProduct() {

        Product product = new Product(
                "Laptop",
                15,
                750.0,
                "Electronics"
        );

        Product saved = service.addProduct(product);

        assertNotNull(saved.getId());

        Product retrieved =
                service.getProductById(saved.getId());

        assertEquals("Laptop", retrieved.getName());
        assertEquals(15, retrieved.getQuantity());

        assertNotNull(retrieved.getCategoryEntity());

        assertEquals(
                "Electronics",
                retrieved.getCategoryEntity().getName()
        );
    }

    @Test
    void testDeleteProduct() {

        Product product = new Product(
                "Mouse",
                10,
                25.0,
                "Accessories"
        );

        Product saved = service.addProduct(product);

        Long id = saved.getId();

        service.deleteProduct(id);

        assertFalse(repository.existsById(id));
    }
}
