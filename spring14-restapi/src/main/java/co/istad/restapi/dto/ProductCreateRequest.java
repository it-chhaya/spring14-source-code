package co.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductCreateRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 1, max = 60, message = "Name must be between 1 and 60 characters")
        String name,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be a positive number")
        BigDecimal price,

        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be a positive number")
        Integer quantity,

        @NotNull(message = "Category ID is required")
        @Positive(message = "Category ID must be a positive number")
        Integer categoryId,

        @NotNull(message = "Availability is required")
        Boolean isAvailable
) {
}

// DTO Naming Convention
// 1. Suffix with DTO e.g. ProductDTO
// 2. ResourceName + Action + DTO (Request/Response)
// e.g. ProductCreateRequest / ProductCreateResponse
