
package com.student.shop.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(

                @NotBlank(message = "Product name is required") @Size(max = 120, message = "Product name cannot exceed 120 characters") String name,

                @Size(max = 1000, message = "Description cannot exceed 1000 characters") String description,

                @NotNull(message = "Price is required") @DecimalMin(value = "0.01", message = "Price must be greater than zero") BigDecimal price,

                @NotNull(message = "Category ID is required") @Positive(message = "Category ID must be positive") Long categoryId,

                @Size(max = 500, message = "Image URL cannot exceed 500 characters") String imageUrl,

                @NotNull(message = "Quantity is required") @Min(value = 0, message = "Quantity cannot be negative") Integer quantity

) {
}
