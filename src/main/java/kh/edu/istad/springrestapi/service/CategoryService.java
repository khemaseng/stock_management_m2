package kh.edu.istad.springrestapi.service;

import kh.edu.istad.springrestapi.dto.CategoryRequest;
import kh.edu.istad.springrestapi.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAllCategories(String name, String sortBy, String direction);

    CategoryResponse getCategoryById(Integer id);

    CategoryResponse createCategory(CategoryRequest request);

    CategoryResponse updateCategory(Integer id, CategoryRequest request);

    void deleteCategory(Integer id);
}