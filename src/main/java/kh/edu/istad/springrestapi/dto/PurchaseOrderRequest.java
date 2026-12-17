package kh.edu.istad.springrestapi.dto;

import kh.edu.istad.springrestapi.model.PurchaseOrderStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record PurchaseOrderRequest(
        String orderNumber,
        PurchaseOrderStatus status,
        Instant expectedDeliveryDate,
        UUID supplierId,
        UUID warehouseId,
        List<PurchaseOrderDetailRequest> details
) {
}