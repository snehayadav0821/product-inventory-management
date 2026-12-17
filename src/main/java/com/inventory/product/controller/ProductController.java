
package com.inventory.product.controller;

import com.inventory.product.entity.Product;
import com.inventory.product.service.ProductService;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import com.inventory.product.dto.ProductRequestDTO;
import com.inventory.product.dto.ProductResponseDTO;
import com.inventory.product.mapper.ProductMapper;
import com.inventory.product.dto.ProductPageDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/products")
@Tag(
        name = "Product Management",
        description = "APIs for managing inventory products"
)
public class ProductController {

    private final ProductService service;
    private final ProductMapper mapper;

    public ProductController(ProductService service, ProductMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // GET - All products
    @Operation(
            summary = "Get all products",
            description = "Retrieves all available inventory products"
    )
    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {

        return service.getAllProducts()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // GET - Product by ID

    @Operation(
            summary = "Get product by ID",
            description = "Retrieves a specific product using its ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product found"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Product not found"
            )
    })
    @GetMapping("/{id}")
    public ProductResponseDTO getProductById(

            @Parameter(
                    description = "Unique product ID",
                    example = "1"
            )
            @PathVariable Long id) {

        Product product = service.getProductById(id);

        return mapper.toDTO(product);
    }

    @Operation(summary = "Search products by name")
    @GetMapping("/search")
    public List<ProductResponseDTO> searchProducts(
            @RequestParam String name) {

        return service.searchByName(name)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Operation(summary = "Filter products by category")
    @GetMapping("/category")
    public List<Product> getByCategory(@RequestParam String category) {
        return service.getByCategory(category);
    }

    @Operation(summary = "Find low-stock products")
    @GetMapping("/low-stock")
    public List<Product> getLowStock(@RequestParam int quantity) {
        return service.getLowStockProducts(quantity);
    }

    @Operation(summary = "Filter products by price")
    @GetMapping("/price")
    public List<Product> getByPrice(@RequestParam double price) {
        return service.getProductsBelowPrice(price);
    }

    @Operation(summary = "Sort products by price")
    @GetMapping("/sort")
    public List<Product> sortProducts() {
        return service.getProductsSortedByPrice();
    }

    @Operation(summary = "Find products within price range")
    @GetMapping("/price-range")
    public List<Product> getPriceRange(
            @RequestParam double min,
            @RequestParam double max) {

        return service.getProductsByPriceRange(min, max);
    }

    @Operation(summary = "Find low stock by category")
    @GetMapping("/category-low-stock")
    public List<Product> getCategoryLowStock(
            @RequestParam String category,
            @RequestParam int quantity) {

        return service.getLowStockByCategory(category, quantity);
    }

    @Operation(summary = "Calculate total quantity")
    @GetMapping("/total-quantity")
    public Long getTotalQuantity() {
        return service.getTotalQuantity();
    }

    @Operation(summary = "Calculate total inventory value")
    @GetMapping("/inventory-value")
    public Double getInventoryValue() {
        return service.getInventoryValue();
    }

    @Operation(summary = "Count products by category")
    @GetMapping("/category-count")
    public Long getCategoryCount(@RequestParam String category) {
        return service.getProductCountByCategory(category);
    }

    @Operation(summary = "Get paginated products")
    @GetMapping("/paginated")
    public ProductPageDTO getPaginatedProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<Product> productPage =
                service.getPaginatedProducts(
                        page, size, sortBy, direction);

        Page<ProductResponseDTO> dtoPage =
                productPage.map(mapper::toDTO);

        return new ProductPageDTO(
                dtoPage.getContent(),
                dtoPage.getNumber(),
                dtoPage.getSize(),
                dtoPage.getTotalElements(),
                dtoPage.getTotalPages(),
                dtoPage.isLast()
        );
    }



    // POST - Add product

    @Operation(
            summary = "Create a new product",
            description = "Adds a product and assigns its category"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid product information"
            )
    })
    @PostMapping
    public ProductResponseDTO addProduct(
            @Valid @RequestBody ProductRequestDTO dto) {

        Product product = mapper.toEntity(dto);

        Product savedProduct = service.addProduct(product);

        return mapper.toDTO(savedProduct);
    }


    // PUT - Update product
    @Operation(summary = "Update product")
    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO dto) {

        Product product = mapper.toEntity(dto);

        Product updatedProduct =
                service.updateProduct(id, product);

        return mapper.toDTO(updatedProduct);
    }


    // DELETE - Delete product
    @Operation(summary = "Delete product")
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {

        service.deleteProduct(id);
    }
}
