
package com.inventory.product.service;

import com.inventory.product.entity.Product;
import java.util.List;
import org.springframework.data.domain.Page;

public interface ProductService {

    Product addProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);


    List<Product> searchByName(String name);

    List<Product> getByCategory(String category);

    List<Product> getLowStockProducts(int quantity);

    List<Product> getProductsBelowPrice(double price);

    List<Product> getProductsSortedByPrice();

    List<Product> getProductsByPriceRange(double min, double max);

    List<Product> getLowStockByCategory(String category, int quantity);

    Long getTotalQuantity();

    Double getInventoryValue();

    Long getProductCountByCategory(String category);

    Page<Product> getPaginatedProducts(
            int page,
            int size,
            String sortBy,
            String direction);

}
