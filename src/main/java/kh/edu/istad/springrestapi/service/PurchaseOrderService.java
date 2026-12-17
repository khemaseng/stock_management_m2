package kh.edu.istad.springrestapi.service;

import kh.edu.istad.springrestapi.dto.PurchaseOrderRequest;
import kh.edu.istad.springrestapi.dto.PurchaseOrderResponse;
import kh.edu.istad.springrestapi.model.PurchaseOrderStatus;

import java.util.List;
import java.util.UUID;

public interface PurchaseOrderService {
    List<PurchaseOrderResponse> getAllPurchaseOrders();
    PurchaseOrderResponse getPurchaseOrderById(UUID id);
    PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request);
    PurchaseOrderResponse updateStatus(UUID id, PurchaseOrderStatus status);
    void deletePurchaseOrder(UUID id);
}