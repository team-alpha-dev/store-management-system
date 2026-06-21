package com.storemanagement.Controller;

import com.storemanagement.model.Category;
import com.storemanagement.service.CategoryService;
import com.storemanagement.service.Observer;
import com.storemanagement.view.CategoriesView;
import com.storemanagement.view.CategoryDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.util.List;

public class CategoryController implements Observer {
    private final CategoriesView view;
    private final CategoryService service;

    public CategoryController(CategoriesView view, CategoryService service) {
        this.view = view;
        this.service = service;
        this.service.addObserver(this);
        initController();
        update();
    }

    private void initController() {
        view.getBtnAdd().addActionListener(this::handleAdd);
        view.getBtnDelete().addActionListener(this::handleDelete);
        view.getBtnRefresh().addActionListener(e -> update());

    }

    private void handleAdd(ActionEvent e) {
        CategoryDialog dialog = new CategoryDialog(null, "افزودن دسته‌بندی");
        dialog.getBtnCancel().addActionListener(ev -> dialog.dispose());
        dialog.getBtnOk().addActionListener(ev -> {
            String name = dialog.getTxtName().getText().trim();
            if (!name.isEmpty()) {
                String id = "CAT-" + System.currentTimeMillis();
                try {
                    service.createCategory(new Category(id, name));
                    dialog.dispose();
                    JOptionPane.showMessageDialog(view, "دسته‌بندی با موفقیت اضافه شد.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        dialog.setVisible(true);
    }

    private void handleDelete(ActionEvent e) {
        int selectedRow = view.getCategoryTable().getSelectedRow();
        if (selectedRow >= 0) {
            String id = (String) view.getTableModel().getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.deleteCategory(id);
            }
        } else {
            JOptionPane.showMessageDialog(view, "لطفاً یک دسته‌بندی را برای حذف انتخاب کنید.");
        }
    }

    @Override
    public void update() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0); // پاک کردن جدول
        List<Category> categories = service.getAllCategories();
        for (Category cat : categories) {
            model.addRow(new Object[]{cat.getId(), cat.getName()});
        }
    }
}