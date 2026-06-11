package com.storemanagement.repository;

import com.storemanagement.model.Category;
import com.storemanagement.repository.CategoryRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CategoryRepositoryTest {

    private final CategoryRepository repository = new CategoryRepository();

    @Test
    void testSaveAndFindAll() {
        Category category = new Category("1", "Electronics");

        repository.save(category);

        List<Category> categories = repository.findAll();

        assertTrue(categories.stream()
                .anyMatch(c -> c.getId().equals("1")));
    }

    @Test
    void testFindById() {
        Category category = new Category("2", "Books");
        repository.save(category);

        Optional<Category> found = repository.findById("2");

        assertTrue(found.isPresent());
        assertEquals("Books", found.get().getName());
    }

    @Test
    void testDeleteById() {
        Category category = new Category("3", "Clothes");
        repository.save(category);

        repository.deleteById("3");

        Optional<Category> found = repository.findById("3");
        assertTrue(found.isEmpty());
    }
}
