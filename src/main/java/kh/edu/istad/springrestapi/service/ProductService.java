package kh.edu.istad.springrestapi.service;

import kh.edu.istad.springrestapi.dto.ProductRequest;
import kh.edu.istad.springrestapi.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAllProducts();

    List<ProductResponse> getAvailableProducts(Boolean isAvailable, Integer minQuantity);

    ProductResponse getProductById(Integer id);

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Integer id, ProductRequest request);

    void deleteProduct(Integer id);
}