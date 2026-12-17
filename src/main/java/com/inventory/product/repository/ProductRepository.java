
package com.inventory.product.repository;

import com.inventory.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findByQuantityLessThan(int quantity);

    List<Product> findByPriceLessThan(double price);

    List<Product> findAllByOrderByPriceAsc();

    // 1. Find products within a price range
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max")
    List<Product> findProductsByPriceRange(
            @Param("min") double min,
            @Param("max") double max);


    // 2. Find low-stock products by category
    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.quantity < :quantity")
    List<Product> findLowStockByCategory(
            @Param("category") String category,
            @Param("quantity") int quantity);


    // 3. Calculate total inventory quantity
    @Query("SELECT COALESCE(SUM(p.quantity), 0) FROM Product p")
    Long calculateTotalQuantity();


    // 4. Calculate total inventory value
    @Query(value = "SELECT COALESCE(SUM(quantity * price), 0) FROM product",
            nativeQuery = true)
    Double calculateInventoryValue();


    // 5. Count products by category
    @Query(value = "SELECT COUNT(*) FROM product WHERE category = :category",
            nativeQuery = true)
    Long countProductsByCategory(
            @Param("category") String category);

}
