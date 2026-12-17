package kh.edu.istad.springrestapi.dto;

import kh.edu.istad.springrestapi.model.PurchaseOrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record PurchaseOrderResponse(
        UUID id,
        String orderNumber,
        PurchaseOrderStatus status,
        BigDecimal totalAmount,
        Instant orderDate,
        Instant expectedDeliveryDate,
        UUID supplierId,
        UUID warehouseId,
        List<PurchaseOrderDetailResponse> details
) {
}