
package com.inventory.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.DecimalMin;
import io.swagger.v3.oas.annotations.media.Schema;

public class ProductRequestDTO {

    @Schema(
            description = "Name of the product",
            example = "Laptop"
    )
    @NotBlank(message = "Product name is required")
    private String name;

    @Schema(
            description = "Available inventory quantity",
            example = "15"
    )
    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity;

    @Schema(
            description = "Price per unit in USD",
            example = "750.00"
    )
    @NotNull(message = "Price is required")
    @DecimalMin(
            value = "0.0",
            message = "Price cannot be negative"
    )
    private Double price;

    @Schema(
            description = "Product category name",
            example = "Electronics"
    )
    @NotBlank(message = "Category is required")
    private String category;

    public ProductRequestDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
