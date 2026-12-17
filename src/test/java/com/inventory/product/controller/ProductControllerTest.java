
package com.inventory.product.controller;

import com.inventory.product.entity.Product;
import com.inventory.product.mapper.ProductMapper;
import com.inventory.product.service.ProductService;
import com.inventory.product.exception.GlobalExceptionHandler;
import com.inventory.product.exception.ProductNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService service;

    private MockMvc mockMvc;
    private Product product;

    @BeforeEach
    void setUp() {

        ProductController controller =
                new ProductController(
                        service,
                        new ProductMapper()
                );

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(
                        new GlobalExceptionHandler()
                )
                .build();

        product = new Product(
                "Laptop",
                15,
                750.0,
                "Electronics"
        );

        product.setId(1L);
    }

    @Test
    void testGetAllProducts() throws Exception {

        when(service.getAllProducts())
                .thenReturn(List.of(product));

        mockMvc.perform(get("/products"))

                .andExpect(status().isOk())

                .andExpect(
                        jsonPath("$[0].name")
                                .value("Laptop")
                )

                .andExpect(
                        jsonPath("$[0].inventoryValue")
                                .value(11250.0)
                );
    }

    @Test
    void testGetProductById() throws Exception {

        when(service.getProductById(1L))
                .thenReturn(product);

        mockMvc.perform(get("/products/1"))

                .andExpect(status().isOk())

                .andExpect(
                        jsonPath("$.name")
                                .value("Laptop")
                );
    }

    @Test
    void testProductNotFound() throws Exception {

        when(service.getProductById(999L))
                .thenThrow(
                        new ProductNotFoundException(
                                "Product not found with ID: 999"
                        )
                );

        mockMvc.perform(get("/products/999"))

                .andExpect(status().isNotFound())

                .andExpect(
                        jsonPath("$.message")
                                .value("Product not found with ID: 999")
                );
    }

    @Test
    void testAddProduct() throws Exception {

        when(service.addProduct(any(Product.class)))
                .thenReturn(product);

        String json = """
                {
                    "name": "Laptop",
                    "quantity": 15,
                    "price": 750.0,
                    "category": "Electronics"
                }
                """;

        mockMvc.perform(
                        post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )

                .andExpect(status().isOk())

                .andExpect(
                        jsonPath("$.name").value("Laptop")
                );
    }

    @Test
    void testInvalidProduct() throws Exception {

        String json = """
                {
                    "name": "Laptop",
                    "quantity": -5,
                    "price": 750.0,
                    "category": "Electronics"
                }
                """;

        mockMvc.perform(
                        post("/products")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                )

                .andExpect(status().isBadRequest());

        verify(service, never()).addProduct(any());
    }

    @Test
    void testDeleteProduct() throws Exception {

        mockMvc.perform(delete("/products/1"))

                .andExpect(status().isOk());

        verify(service).deleteProduct(1L);
    }
}
