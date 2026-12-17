
package com.inventory.product.service;

import com.inventory.product.dto.CategoryResponseDTO;
import com.inventory.product.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<CategoryResponseDTO> getAllCategories() {

        return repository.findAll()
                .stream()
                .map(category ->
                        new CategoryResponseDTO(
                                category.getId(),
                                category.getName()
                        )
                )
                .toList();
    }
}
