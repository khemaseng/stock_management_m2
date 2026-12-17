package kh.edu.istad.springrestapi.service.impl;

import kh.edu.istad.springrestapi.dto.PurchaseOrderDetailRequest;
import kh.edu.istad.springrestapi.dto.PurchaseOrderRequest;
import kh.edu.istad.springrestapi.dto.PurchaseOrderResponse;
import kh.edu.istad.springrestapi.mapper.PurchaseOrderMapper;
import kh.edu.istad.springrestapi.model.*;
import kh.edu.istad.springrestapi.repository.ProductRepository;
import kh.edu.istad.springrestapi.repository.PurchaseOrderRepository;
import kh.edu.istad.springrestapi.repository.SupplierRepository;
import kh.edu.istad.springrestapi.repository.WarehouseRepository;
import kh.edu.istad.springrestapi.service.PurchaseOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final SupplierRepository supplierRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductRepository productRepository;
    private final PurchaseOrderMapper purchaseOrderMapper;

    @Override
    public List<PurchaseOrderResponse> getAllPurchaseOrders() {
        return purchaseOrderRepository.findAll()
                .stream()
                .map(purchaseOrderMapper::toResponse)
                .toList();
    }

    @Override
    public PurchaseOrderResponse getPurchaseOrderById(UUID id) {
        PurchaseOrder order = findOrderOrThrow(id);
        return purchaseOrderMapper.toResponse(order);
    }

    @Override
    @Transactional
    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request) {
        if (purchaseOrderRepository.existsByOrderNumber(request.orderNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Order number already exists: " + request.orderNumber()
            );
        }

        Supplier supplier = supplierRepository.findById(request.supplierId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Supplier not found with id: " + request.supplierId()
                ));

        Warehouse warehouse = warehouseRepository.findById(request.warehouseId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Warehouse not found with id: " + request.warehouseId()
                ));

        PurchaseOrder order = new PurchaseOrder();
        order.setOrderNumber(request.orderNumber());
        order.setStatus(request.status() != null ? request.status() : PurchaseOrderStatus.PENDING);
        order.setOrderDate(Instant.now());
        order.setExpectedDeliveryDate(request.expectedDeliveryDate());
        order.setSupplier(supplier);
        order.setWarehouse(warehouse);

        List<PurchaseOrderDetail> details = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        if (request.details() != null) {
            for (PurchaseOrderDetailRequest item : request.details()) {
                Product product = productRepository.findById(item.productId())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Product not found with id: " + item.productId()
                        ));

                BigDecimal subtotal = item.unitPrice().multiply(BigDecimal.valueOf(item.quantity()));
                totalAmount = totalAmount.add(subtotal);

                PurchaseOrderDetail detail = new PurchaseOrderDetail();
                detail.setPurchaseOrder(order);
                detail.setProduct(product);
                detail.setQuantity(item.quantity());
                detail.setUnitPrice(item.unitPrice());
                detail.setSubtotal(subtotal);
                details.add(detail);
            }
        }

        order.setTotalAmount(totalAmount);
        order.setPurchaseOrderDetails(details);

        PurchaseOrder saved = purchaseOrderRepository.save(order);
        return purchaseOrderMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public PurchaseOrderResponse updateStatus(UUID id, PurchaseOrderStatus status) {
        PurchaseOrder order = findOrderOrThrow(id);
        order.setStatus(status);
        PurchaseOrder updated = purchaseOrderRepository.save(order);
        return purchaseOrderMapper.toResponse(updated);
    }

    @Override
    public void deletePurchaseOrder(UUID id) {
        PurchaseOrder order = findOrderOrThrow(id);
        purchaseOrderRepository.delete(order);
    }

    private PurchaseOrder findOrderOrThrow(UUID id) {
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "PurchaseOrder not found with id: " + id
                ));
    }
}