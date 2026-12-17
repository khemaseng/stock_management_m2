package kh.edu.istad.springrestapi.service.impl;

import kh.edu.istad.springrestapi.dto.CategoryRequest;
import kh.edu.istad.springrestapi.dto.CategoryResponse;
import kh.edu.istad.springrestapi.mapper.CategoryMapper;
import kh.edu.istad.springrestapi.model.Category;
import kh.edu.istad.springrestapi.repository.CategoryRepository;
import kh.edu.istad.springrestapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> getAllCategories(String name, String sortBy, String direction) {
        String filterName = name == null ? "" : name.trim();
        String sortField = (sortBy == null || sortBy.isBlank()) ? "id" : sortBy;
        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Sort sort = Sort.by(sortDirection, sortField);
        return categoryRepository.filterCategories(filterName, sort)
                .stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        Category category = findCategoryOrThrow(id);
        return categoryMapper.mapCategoryToCategoryResponse(category);
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        Category category = categoryMapper.mapCategoryRequestToCategory(request);
        if (category.getIcon() == null || category.getIcon().isBlank()) {
            category.setIcon("default.png");
        }
        Category saved = categoryRepository.save(category);
        return categoryMapper.mapCategoryToCategoryResponse(saved);
    }

    @Override
    public CategoryResponse updateCategory(Integer id, CategoryRequest request) {
        Category category = findCategoryOrThrow(id);
        category.setName(request.name());
        if (request.icon() != null && !request.icon().isBlank()) {
            category.setIcon(request.icon());
        }
        Category updated = categoryRepository.save(category);
        return categoryMapper.mapCategoryToCategoryResponse(updated);
    }

    @Override
    public void deleteCategory(Integer id) {
        Category category = findCategoryOrThrow(id);
        categoryRepository.delete(category);
    }

    private Category findCategoryOrThrow(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found with id: " + id
                ));
    }
}