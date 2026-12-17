
package com.inventory.product.service;

import com.inventory.product.entity.Product;
import com.inventory.product.entity.Category;
import com.inventory.product.repository.ProductRepository;
import com.inventory.product.repository.CategoryRepository;
import com.inventory.product.exception.ProductNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductServiceImpl service;

    private Product product;
    private Category category;

    @BeforeEach
    void setUp() {

        category = new Category("Electronics");
        category.setId(1L);

        product = new Product(
                "Laptop",
                15,
                750.0,
                "Electronics"
        );

        product.setId(1L);
        product.setCategoryEntity(category);
    }

    @Test
    void testGetAllProducts() {

        when(repository.findAll())
                .thenReturn(List.of(product));

        List<Product> result = service.getAllProducts();

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());

        verify(repository).findAll();
    }

    @Test
    void testGetProductById() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = service.getProductById(1L);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals(15, result.getQuantity());
    }

    @Test
    void testProductNotFound() {

        when(repository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ProductNotFoundException.class,
                () -> service.getProductById(999L)
        );
    }

    @Test
    void testAddProduct() {

        when(categoryRepository
                .findByNameIgnoreCase("Electronics"))
                .thenReturn(Optional.of(category));

        when(repository.save(product))
                .thenReturn(product);

        Product result = service.addProduct(product);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals(category, result.getCategoryEntity());

        verify(repository).save(product);
    }

    @Test
    void testNegativeQuantity() {

        product.setQuantity(-5);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addProduct(product)
        );

        verify(repository, never()).save(any());
    }

    @Test
    void testUpdateProduct() {

        Product updated = new Product(
                "Laptop",
                25,
                700.0,
                "Electronics"
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        when(categoryRepository
                .findByNameIgnoreCase("Electronics"))
                .thenReturn(Optional.of(category));

        when(repository.save(product))
                .thenReturn(product);

        Product result = service.updateProduct(1L, updated);

        assertEquals(25, result.getQuantity());
        assertEquals(700.0, result.getPrice(), 0.001);

        verify(repository).save(product);
    }

    @Test
    void testDeleteProduct() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        service.deleteProduct(1L);

        verify(repository).delete(product);
    }

    @Test
    void testInventoryValue() {

        when(repository.calculateInventoryValue())
                .thenReturn(11250.0);

        Double result = service.getInventoryValue();

        assertEquals(11250.0, result, 0.001);
    }
}
