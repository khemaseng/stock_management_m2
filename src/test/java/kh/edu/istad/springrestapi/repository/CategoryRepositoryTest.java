package kh.edu.istad.springrestapi.repository;

import kh.edu.istad.springrestapi.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories() {
        String name = "nics";
        Sort sort = Sort.by(Sort.Direction.ASC, "id", "name");

        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach(category ->
                System.out.println("Category Found: " + category.getId() + " - " + category.getName())
        );
    }
}