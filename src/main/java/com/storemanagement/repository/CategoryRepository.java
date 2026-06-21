package com.storemanagement.repository;

import com.storemanagement.model.Category;
import com.storemanagement.util.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CategoryRepository {

    private static final String FILE_PATH = "data/categories.json";

    public List<Category> findAll() {
        List<Category> categories = FileUtils.readListFromFile(FILE_PATH, Category.class);
        return categories != null ? categories : new ArrayList<>();
    }

    public Optional<Category> findById(String id) {
        return findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public void save(Category category) {
        List<Category> categories = findAll();

        boolean exists = categories.stream()
                .anyMatch(c -> c.getId().equals(category.getId()));

        if (!exists) {
            categories.add(category);
            FileUtils.writeToFile(FILE_PATH, categories);
        }
    }

    public boolean update(Category updatedCategory) {
        List<Category> categories = findAll();

        for (int i = 0; i < categories.size(); i++) {
            Category current = categories.get(i);
            if (current.getId().equals(updatedCategory.getId())) {
                current.setName(updatedCategory.getName());
                FileUtils.writeToFile(FILE_PATH, categories);
                return true;
            }
        }

        return false;
    }

    public void deleteById(String id) {
        List<Category> categories = findAll();
        categories.removeIf(c -> c.getId().equals(id));
        FileUtils.writeToFile(FILE_PATH, categories);
    }
}
