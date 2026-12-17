package kh.edu.istad.springrestapi.controller;

import kh.edu.istad.springrestapi.dto.PurchaseOrderRequest;
import kh.edu.istad.springrestapi.dto.PurchaseOrderResponse;
import kh.edu.istad.springrestapi.model.PurchaseOrderStatus;
import kh.edu.istad.springrestapi.service.PurchaseOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/purchase-orders")
@RequiredArgsConstructor
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    @GetMapping
    public List<PurchaseOrderResponse> getAllPurchaseOrders() {
        return purchaseOrderService.getAllPurchaseOrders();
    }

    @GetMapping("/{id}")
    public PurchaseOrderResponse getPurchaseOrderById(@PathVariable UUID id) {
        return purchaseOrderService.getPurchaseOrderById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrderResponse createPurchaseOrder(@RequestBody PurchaseOrderRequest request) {
        return purchaseOrderService.createPurchaseOrder(request);
    }

    @PatchMapping("/{id}/status")
    public PurchaseOrderResponse updateStatus(
            @PathVariable UUID id,
            @RequestParam PurchaseOrderStatus status
    ) {
        return purchaseOrderService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePurchaseOrder(@PathVariable UUID id) {
        purchaseOrderService.deletePurchaseOrder(id);
    }
}