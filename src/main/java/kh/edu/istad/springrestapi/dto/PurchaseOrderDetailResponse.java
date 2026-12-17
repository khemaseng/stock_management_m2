package kh.edu.istad.springrestapi.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record PurchaseOrderDetailResponse(
        UUID id,
        Integer productId,
        String productName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {
}