package kh.edu.istad.springrestapi.mapper;

import kh.edu.istad.springrestapi.dto.CategoryRequest;
import kh.edu.istad.springrestapi.dto.CategoryResponse;
import kh.edu.istad.springrestapi.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse mapCategoryToCategoryResponse(Category category);

    @Mapping(target = "id", ignore = true)
    Category mapCategoryRequestToCategory(CategoryRequest categoryRequest);
}