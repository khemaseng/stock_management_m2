package kh.edu.istad.springrestapi.dto;

import java.math.BigDecimal;

public record PurchaseOrderDetailRequest(
        Integer productId,
        Integer quantity,
        BigDecimal unitPrice
) {
}