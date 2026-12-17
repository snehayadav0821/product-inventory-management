
package com.inventory.product.controller;

import com.inventory.product.dto.CategoryResponseDTO;
import com.inventory.product.service.CategoryService;

import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/categories")
@Tag(
        name = "Category Management",
        description = "APIs for managing product categories"
)
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @Operation(
            summary = "Get all categories",
            description = "Retrieves all available product categories"
    )
    @GetMapping
    public List<CategoryResponseDTO> getAllCategories() {

        return service.getAllCategories();
    }
}
