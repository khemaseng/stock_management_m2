package kh.edu.istad.springrestapi.mapper;

import kh.edu.istad.springrestapi.dto.ProductRequest;
import kh.edu.istad.springrestapi.dto.ProductResponse;
import kh.edu.istad.springrestapi.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse mapProductToProductResponse(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "supplier", ignore = true)
    @Mapping(target = "inventories", ignore = true)
    @Mapping(target = "purchaseOrderDetails", ignore = true)
    Product mapProductRequestToProduct(ProductRequest productRequest);
}