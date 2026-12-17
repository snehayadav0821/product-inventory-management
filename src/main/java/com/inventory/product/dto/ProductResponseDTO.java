
package com.inventory.product.dto;
import io.swagger.v3.oas.annotations.media.Schema;

public class ProductResponseDTO {


    @Schema(description = "Unique product ID", example = "1")
    private Long id;

    @Schema(description = "Product name", example = "Laptop")
    private String name;

    @Schema(description = "Available stock", example = "15")
    private int quantity;

    @Schema(description = "Unit price in USD", example = "750")
    private double price;

    @Schema(description = "Product category", example = "Electronics")
    private String category;

    @Schema(
            description = "Total value calculated as quantity multiplied by price",
            example = "11250"
    )
    private double inventoryValue;

    public ProductResponseDTO(
            Long id,
            String name,
            int quantity,
            double price,
            String category,
            double inventoryValue) {

        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
        this.inventoryValue = inventoryValue;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public double getInventoryValue() {
        return inventoryValue;
    }
}
