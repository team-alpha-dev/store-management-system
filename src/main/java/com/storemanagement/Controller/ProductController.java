package com.storemanagement.Controller;

import com.storemanagement.model.Category;
import com.storemanagement.model.Product;
import com.storemanagement.service.CategoryService;
import com.storemanagement.service.Observer;
import com.storemanagement.service.ProductService;
import com.storemanagement.view.ProductDialog;
import com.storemanagement.view.ProductsView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.util.List;

public class ProductController implements Observer {
    private final ProductsView view;
    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductController(ProductsView view, ProductService productService, CategoryService categoryService) {
        this.view = view;
        this.productService = productService;
        this.categoryService = categoryService;

        this.productService.addObserver(this);
        initController();
        update();
    }

    private void initController() {
        view.getBtnAdd().addActionListener(this::handleAdd);
        view.getBtnDelete().addActionListener(this::handleDelete);
        view.getBtnRefresh().addActionListener(e -> update());
    }

    private void handleAdd(ActionEvent e) {
        ProductDialog dialog = new ProductDialog(null, "افزودن کالای جدید");

        // پر کردن ComboBox دسته‌بندی‌ها در فرم
        JComboBox<String> cmbCategory = dialog.getCmbCategory();
        cmbCategory.removeAllItems();
        List<Category> categories = categoryService.getAllCategories();
        for (Category cat : categories) {
            cmbCategory.addItem(cat.getName() + " - " + cat.getId());
        }

        dialog.getBtnCancel().addActionListener(ev -> dialog.dispose());
        dialog.getBtnOk().addActionListener(ev -> {
            try {
                String code = dialog.getTxtCode().getText().trim();
                String name = dialog.getTxtName().getText().trim();
                long price = Long.parseLong(dialog.getTxtPrice().getText().trim());
                int stock = (Integer) dialog.getSpnStock().getValue();

                String selectedCategory = (String) cmbCategory.getSelectedItem();
                String categoryId = selectedCategory != null ? selectedCategory.split(" - ")[1] : "";

                Product product = new Product(code, name, price, stock, categoryId);
                productService.createProduct(product);

                dialog.dispose();
                JOptionPane.showMessageDialog(view, "کالا با موفقیت ثبت شد.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "لطفاً قیمت و موجودی را به صورت عددی معتبر وارد کنید.", "خطای ورودی", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
            }
        });
        dialog.setVisible(true);
    }

    private void handleDelete(ActionEvent e) {
        int selectedRow = view.getProductTable().getSelectedRow();
        if (selectedRow >= 0) {
            String code = (String) view.getTableModel().getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف این کالا مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                productService.removeProduct(code);
            }
        } else {
            JOptionPane.showMessageDialog(view, "لطفاً یک کالا را برای حذف انتخاب کنید.");
        }
    }

    @Override
    public void update() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        for (Product p : productService.getAllProducts()) {
            model.addRow(new Object[]{p.getCode(), p.getName(), p.getPrice(), p.getStock(), p.getCategoryId()});
        }


        JComboBox<String> cmbFilter = view.getCmbCategoryFilter();
        cmbFilter.removeAllItems();
        cmbFilter.addItem("همه");
        for (Category cat : categoryService.getAllCategories()) {
            cmbFilter.addItem(cat.getName());
        }
    }
}