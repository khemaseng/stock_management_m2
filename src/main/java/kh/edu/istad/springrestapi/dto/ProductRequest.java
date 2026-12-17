package kh.edu.istad.springrestapi.dto;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable,
        Integer categoryId
) {
}