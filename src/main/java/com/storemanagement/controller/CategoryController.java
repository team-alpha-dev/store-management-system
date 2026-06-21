package com.storemanagement.controller;

import com.storemanagement.model.Category;
import com.storemanagement.service.CategoryService;
import com.storemanagement.view.CategoriesView;
import com.storemanagement.view.CategoryDialog;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.UUID;

public class CategoryController {
    private final CategoriesView view;
    private final CategoryService categoryService;

    public CategoryController(CategoriesView view, CategoryService categoryService) {
        this.view = view;
        this.categoryService = categoryService;

        initializeListeners();
        loadCategories();
    }

    private void initializeListeners() {
        view.getBtnAdd().addActionListener(e -> addCategory());
        view.getBtnEdit().addActionListener(e -> editCategory());
        view.getBtnDelete().addActionListener(e -> deleteCategory());
        view.getBtnRefresh().addActionListener(e -> loadCategories());
    }

    private void loadCategories() {
        try {
            List<Category> categories = categoryService.getAllCategories();
            var tableModel = view.getTableModel();
            tableModel.setRowCount(0);

            for (Category category : categories) {
                tableModel.addRow(new Object[]{
                        category.getId(),
                        category.getName()
                });
            }
        } catch (Exception e) {
            showError("خطا در بارگذاری دسته‌بندی‌ها: " + e.getMessage());
        }
    }

    private void addCategory() {
        CategoryDialog dialog = new CategoryDialog(getParentFrame(), "افزودن دسته‌بندی جدید");
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            String name = dialog.getTxtName().getText().trim();

            if (!validateInput(name)) {
                return;
            }

            try {
                String id = generateCategoryId();
                Category category = new Category(id, name);
                categoryService.createCategory(category);
                loadCategories();
                showMessage("دسته‌بندی با موفقیت اضافه شد.");
            } catch (Exception e) {
                showError("خطا در افزودن دسته‌بندی: " + e.getMessage());
            }
        }
    }

    private void editCategory() {
        int selectedRow = view.getCategoryTable().getSelectedRow();
        if (selectedRow == -1) {
            showError("لطفاً یک دسته‌بندی را انتخاب کنید.");
            return;
        }

        String id = view.getTableModel().getValueAt(selectedRow, 0).toString();
        String currentName = view.getTableModel().getValueAt(selectedRow, 1).toString();

        CategoryDialog dialog = new CategoryDialog(getParentFrame(), "ویرایش دسته‌بندی");
        dialog.getTxtName().setText(currentName);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            String newName = dialog.getTxtName().getText().trim();

            if (!validateInput(newName)) {
                return;
            }

            try {
                Category updatedCategory = new Category(id, newName);
                categoryService.updateCategory(updatedCategory);
                loadCategories();
                showMessage("دسته‌بندی با موفقیت ویرایش شد.");
            } catch (Exception e) {
                showError("خطا در ویرایش دسته‌بندی: " + e.getMessage());
            }
        }
    }

    private void deleteCategory() {
        int selectedRow = view.getCategoryTable().getSelectedRow();
        if (selectedRow == -1) {
            showError("لطفاً یک دسته‌بندی را انتخاب کنید.");
            return;
        }

        String id = view.getTableModel().getValueAt(selectedRow, 0).toString();
        String name = view.getTableModel().getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
                getParentFrame(),
                "آیا از حذف دسته‌بندی '" + name + "' اطمینان دارید؟",
                "تأیید حذف",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                categoryService.deleteCategory(id);
                loadCategories();
                showMessage("دسته‌بندی با موفقیت حذف شد.");
            } catch (Exception e) {
                showError("خطا در حذف دسته‌بندی: " + e.getMessage());
            }
        }
    }

    private boolean validateInput(String name) {
        if (name.isEmpty()) {
            showError("نام دسته‌بندی نمی‌تواند خالی باشد.");
            return false;
        }
        return true;
    }

    private String generateCategoryId() {
        return "CAT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private JFrame getParentFrame() {
        return (JFrame) SwingUtilities.getWindowAncestor(view);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(getParentFrame(), message, "پیام", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(getParentFrame(), message, "خطا", JOptionPane.ERROR_MESSAGE);
    }
}
