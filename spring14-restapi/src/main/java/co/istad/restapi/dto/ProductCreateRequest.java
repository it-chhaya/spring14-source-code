package co.istad.restapi.dto;

import java.math.BigDecimal;

public record ProductCreateRequest(
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Integer categoryId,
        Boolean isAvailable
) {
}

// DTO Naming Convention
// 1. Suffix with DTO e.g. ProductDTO
// 2. ResourceName + Action + DTO (Request/Response)
// e.g. ProductCreateRequest / ProductCreateResponse
