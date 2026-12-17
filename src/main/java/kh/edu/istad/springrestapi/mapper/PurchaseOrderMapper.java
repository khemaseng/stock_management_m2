package kh.edu.istad.springrestapi.mapper;

import kh.edu.istad.springrestapi.dto.PurchaseOrderDetailResponse;
import kh.edu.istad.springrestapi.dto.PurchaseOrderResponse;
import kh.edu.istad.springrestapi.model.PurchaseOrder;
import kh.edu.istad.springrestapi.model.PurchaseOrderDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PurchaseOrderMapper {

    @Mapping(source = "supplier.id", target = "supplierId")
    @Mapping(source = "warehouse.id", target = "warehouseId")
    @Mapping(source = "purchaseOrderDetails", target = "details")
    PurchaseOrderResponse toResponse(PurchaseOrder purchaseOrder);

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    PurchaseOrderDetailResponse toDetailResponse(PurchaseOrderDetail detail);
}