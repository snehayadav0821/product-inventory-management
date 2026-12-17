
package com.inventory.product.service;

import com.inventory.product.entity.Product;
import com.inventory.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.inventory.product.exception.ProductNotFoundException;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.Set;
import com.inventory.product.entity.Category;
import com.inventory.product.repository.CategoryRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;


    public ProductServiceImpl(ProductRepository repository,
                              CategoryRepository categoryRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    private Category findOrCreateCategory(String name) {

        String categoryName = name.trim();

        return categoryRepository
                .findByNameIgnoreCase(categoryName)
                .orElseGet(() ->
                        categoryRepository.save(
                                new Category(categoryName)
                        )
                );
    }

    @Override
    @Transactional
    public Product addProduct(Product product) {

        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }

        Category category =
                findOrCreateCategory(product.getCategory());

        product.setCategoryEntity(category);
        product.setCategory(category.getName());

        return repository.save(product);
    }


    @Override
    public List<Product> getAllProducts() {
        return repository.findAll();
    }


    @Override
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with ID: " + id
                        )
                );
    }

    @Override
    @Transactional
    public Product updateProduct(
            Long id,
            Product updatedProduct) {

        Product existing = getProductById(id);

        Category category =
                findOrCreateCategory(
                        updatedProduct.getCategory());

        existing.setName(updatedProduct.getName());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setPrice(updatedProduct.getPrice());

        existing.setCategory(category.getName());
        existing.setCategoryEntity(category);

        return repository.save(existing);
    }


    @Override
    public void deleteProduct(Long id) {

        Product existing = getProductById(id);

        repository.delete(existing);
    }

    @Override
    public List<Product> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Product> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    @Override
    public List<Product> getLowStockProducts(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    @Override
    public List<Product> getProductsBelowPrice(double price) {
        return repository.findByPriceLessThan(price);
    }

    @Override
    public List<Product> getProductsSortedByPrice() {
        return repository.findAllByOrderByPriceAsc();
    }

    @Override
    public List<Product> getProductsByPriceRange(double min, double max) {

        if (min < 0 || max < min) {
            throw new IllegalArgumentException("Invalid price range");
        }

        return repository.findProductsByPriceRange(min, max);
    }

    @Override
    public List<Product> getLowStockByCategory(String category, int quantity) {
        return repository.findLowStockByCategory(category, quantity);
    }

    @Override
    public Long getTotalQuantity() {
        return repository.calculateTotalQuantity();
    }

    @Override
    public Double getInventoryValue() {
        return repository.calculateInventoryValue();
    }

    @Override
    public Long getProductCountByCategory(String category) {
        return repository.countProductsByCategory(category);
    }

    @Override
    public Page<Product> getPaginatedProducts(
            int page,
            int size,
            String sortBy,
            String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Invalid page number or page size");
        }

        if (!Set.of("id", "name", "quantity", "price", "category")
                .contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sorting field");
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            throw new IllegalArgumentException(
                    "Direction must be asc or desc");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        if (!sortBy.equals("id")) {
            sort = sort.and(Sort.by("id").ascending());
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findAll(pageable);
    }


}