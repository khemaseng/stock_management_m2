package kh.edu.istad.springrestapi.mapper;

import kh.edu.istad.springrestapi.dto.CategoryRequest;
import kh.edu.istad.springrestapi.dto.CategoryResponse;
import kh.edu.istad.springrestapi.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setIcon(request.icon());
        return category;
    }

    public void updateEntity(Category category, CategoryRequest request) {
        category.setName(request.name());
        if (request.icon() != null) {
            category.setIcon(request.icon());
        }
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getIcon()
        );
    }
}
