package com.storemanagement.service;

import com.storemanagement.model.Category;
import com.storemanagement.repository.CategoryRepository;
import com.storemanagement.util.Validators;

import java.util.List;

public class CategoryService extends AbstractService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public void createCategory(Category category) {

        Validators.validateCategory(category);

        categoryRepository.save(category);

        notifyObservers();
    }

    public void updateCategory(Category category) {

        Validators.validateCategory(category);

        boolean updated = categoryRepository.update(category);

        if (!updated) {
            throw new RuntimeException("دسته‌بندی پیدا نشد");
        }

        notifyObservers();
    }

    public void deleteCategory(String id) {

        categoryRepository.deleteById(id);

        notifyObservers();
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category findCategoryById(String id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
