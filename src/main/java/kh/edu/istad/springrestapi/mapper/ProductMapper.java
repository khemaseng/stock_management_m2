package kh.edu.istad.springrestapi.mapper;

import kh.edu.istad.springrestapi.dto.ProductRequest;
import kh.edu.istad.springrestapi.dto.ProductResponse;
import kh.edu.istad.springrestapi.model.Category;
import kh.edu.istad.springrestapi.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request, Category category) {
        Product product = new Product();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        product.setIsAvailable(request.isAvailable() != null ? request.isAvailable() : true);
        product.setCategory(category);
        return product;
    }

    public void updateEntity(Product product, ProductRequest request, Category category) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        if (request.isAvailable() != null) {
            product.setIsAvailable(request.isAvailable());
        }
        product.setCategory(category);
    }

    public ProductResponse toResponse(Product product) {
        Category category = product.getCategory();
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getIsAvailable(),
                category != null ? category.getId() : null,
                category != null ? category.getName() : null
        );
    }
}