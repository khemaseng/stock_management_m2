package kh.edu.istad.springrestapi.service.impl;

import kh.edu.istad.springrestapi.dto.ProductRequest;
import kh.edu.istad.springrestapi.dto.ProductResponse;
import kh.edu.istad.springrestapi.mapper.ProductMapper;
import kh.edu.istad.springrestapi.model.Category;
import kh.edu.istad.springrestapi.model.Product;
import kh.edu.istad.springrestapi.repository.CategoryRepository;
import kh.edu.istad.springrestapi.repository.ProductRepository;
import kh.edu.istad.springrestapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> getAvailableProducts(Boolean isAvailable, Integer minQuantity) {
        return productRepository.findAvailableProducts(isAvailable, minQuantity)
                .stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Integer id) {
        Product product = findProductOrThrow(id);
        return productMapper.mapProductToProductResponse(product);
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        Category category = findCategoryOrThrow(request.categoryId());
        Product product = productMapper.mapProductRequestToProduct(request);
        product.setCategory(category);
        if (product.getIsAvailable() == null) {
            product.setIsAvailable(request.isAvailable() != null ? request.isAvailable() : true);
        }
        Product saved = productRepository.save(product);
        return productMapper.mapProductToProductResponse(saved);
    }

    @Override
    public ProductResponse updateProduct(Integer id, ProductRequest request) {
        Product product = findProductOrThrow(id);
        Category category = findCategoryOrThrow(request.categoryId());

        product.setName(request.name());
        product.setSkuCode(request.skuCode());
        product.setDescription(request.description());
        product.setPriceOut(request.priceOut());
        product.setAlertQuantity(request.alertQuantity());
        product.setUnitOfMeasure(request.unitOfMeasure());
        if (request.isAvailable() != null) {
            product.setIsAvailable(request.isAvailable());
        }
        product.setCategory(category);

        Product updated = productRepository.save(product);
        return productMapper.mapProductToProductResponse(updated);
    }

    @Override
    public void deleteProduct(Integer id) {
        Product product = findProductOrThrow(id);
        productRepository.delete(product);
    }

    private Product findProductOrThrow(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with id: " + id
                ));
    }

    private Category findCategoryOrThrow(Integer categoryId) {
        if (categoryId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "categoryId is required");
        }
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with id: " + categoryId
                ));
    }
}