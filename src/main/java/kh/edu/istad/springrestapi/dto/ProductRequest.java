package kh.edu.istad.springrestapi.dto;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        String skuCode,
        String description,
        BigDecimal priceOut,
        Integer alertQuantity,
        Boolean isAvailable,
        String unitOfMeasure,
        Integer categoryId
) {
}