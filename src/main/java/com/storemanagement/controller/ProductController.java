package com.storemanagement.controller;

import com.storemanagement.model.Category;
import com.storemanagement.model.Product;
import com.storemanagement.service.CategoryService;
import com.storemanagement.service.ProductService;
import com.storemanagement.service.Observer;
import com.storemanagement.view.ProductsView;
import com.storemanagement.view.ProductDialog;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ProductController implements Observer {
    private final ProductsView view;
    private final ProductService productService;
    private final CategoryService categoryService;
    private boolean showLowStockOnly = false;

    public ProductController(ProductsView view, ProductService productService, CategoryService categoryService) {
        this.view = view;
        this.productService = productService;
        this.categoryService = categoryService;

        this.productService.addObserver(this);
        this.categoryService.addObserver(this);

        initController();
        update();
    }

    private void initController() {
        view.getBtnAdd().addActionListener(this::handleAdd);
        view.getBtnEdit().addActionListener(this::handleEdit);
        view.getBtnDelete().addActionListener(this::handleDelete);
        view.getBtnLowStock().addActionListener(this::handleLowStockFilter);
        view.getBtnRefresh().addActionListener(e -> update());

        view.getCmbCategoryFilter().addActionListener(e -> updateProductTable());

        view.getTxtSearch().getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { updateProductTable(); }
            @Override public void removeUpdate(DocumentEvent e) { updateProductTable(); }
            @Override public void changedUpdate(DocumentEvent e) { updateProductTable(); }
        });
    }

    private void handleAdd(ActionEvent e) {
        ProductDialog dialog = new ProductDialog(null, "افزودن کالا");
        dialog.getTxtCode().setEnabled(false);
        populateDialogCategories(dialog);

        dialog.getBtnCancel().addActionListener(ev -> dialog.dispose());
        dialog.getBtnOk().addActionListener(ev -> {
            try {
                String name = dialog.getTxtName().getText().trim();
                String priceStr = dialog.getTxtPrice().getText().trim();
                int stock = (int) dialog.getSpnStock().getValue();
                String categoryName = (String) dialog.getCmbCategory().getSelectedItem();

                if (name.isEmpty() || priceStr.isEmpty() || categoryName == null) {
                    JOptionPane.showMessageDialog(dialog, "لطفاً تمام فیلدها را با دقت کامل کنید.");
                    return;
                }

                long price = Long.parseLong(priceStr);

                Category selectedCat = categoryService.getAllCategories().stream()
                        .filter(c -> c.getName() != null && c.getName().trim().equals(categoryName.trim()))
                        .findFirst()
                        .orElse(null);

                if (selectedCat == null) {
                    JOptionPane.showMessageDialog(dialog, "دسته‌بندی انتخاب شده یافت نشد.");
                    return;
                }

                Product p = new Product();
                p.setName(name);
                p.setPrice(price);
                p.setStock(stock);
                p.setCategoryId(selectedCat.getId()); // ذخیره امن آیدی واقعی

                productService.createProduct(p);
                dialog.dispose();
                JOptionPane.showMessageDialog(view, "کالا با موفقیت ثبت شد.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "لطفاً مبلغ معتبری وارد کنید.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "خطا: " + ex.getMessage());
            }
        });
        dialog.setVisible(true);
    }

    private void handleEdit(ActionEvent e) {
        int selectedRow = view.getProductTable().getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک کالا را از جدول انتخاب کنید.");
            return;
        }

        String code = (String) view.getTableModel().getValueAt(selectedRow, 0);
        Product product = productService.getAllProducts().stream()
                .filter(p -> p.getCode().equals(code))
                .findFirst()
                .orElse(null);

        if (product != null) {
            ProductDialog dialog = new ProductDialog(null, "ویرایش کالا");
            dialog.getTxtCode().setText(product.getCode());
            dialog.getTxtCode().setEnabled(false);
            dialog.getTxtName().setText(product.getName());
            dialog.getTxtPrice().setText(String.valueOf(product.getPrice()));
            dialog.getSpnStock().setValue(product.getStock());
            populateDialogCategories(dialog);

            Category currentCat = categoryService.findCategoryById(product.getCategoryId());
            if (currentCat != null) {
                dialog.getCmbCategory().setSelectedItem(currentCat.getName());
            }

            dialog.getBtnCancel().addActionListener(ev -> dialog.dispose());
            dialog.getBtnOk().addActionListener(ev -> {
                try {
                    String name = dialog.getTxtName().getText().trim();
                    String priceStr = dialog.getTxtPrice().getText().trim();
                    int stock = (int) dialog.getSpnStock().getValue();
                    String categoryName = (String) dialog.getCmbCategory().getSelectedItem();

                    if (name.isEmpty() || priceStr.isEmpty() || categoryName == null) {
                        JOptionPane.showMessageDialog(dialog, "فیلدها نباید خالی باشند.");
                        return;
                    }

                    long price = Long.parseLong(priceStr);

                    Category selectedCat = categoryService.getAllCategories().stream()
                            .filter(c -> c.getName() != null && c.getName().trim().equals(categoryName.trim()))
                            .findFirst()
                            .orElse(null);

                    if (selectedCat == null) {
                        JOptionPane.showMessageDialog(dialog, "دسته‌بندی انتخاب شده یافت نشد.");
                        return;
                    }

                    product.setName(name);
                    product.setPrice(price);
                    product.setStock(stock);
                    product.setCategoryId(selectedCat.getId());

                    productService.updateProduct(product);
                    dialog.dispose();
                    JOptionPane.showMessageDialog(view, "کالا با موفقیت بروزرسانی شد.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "قیمت کالا نامعتبر است.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "خطا: " + ex.getMessage());
                }
            });
            dialog.setVisible(true);
        }
    }

    private void handleDelete(ActionEvent e) {
        int selectedRow = view.getProductTable().getSelectedRow();
        if (selectedRow >= 0) {
            String code = (String) view.getTableModel().getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف این کالا مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                productService.removeProduct(code);
                JOptionPane.showMessageDialog(view, "کالا حذف شد.");
            }
        } else {
            JOptionPane.showMessageDialog(view, "لطفاً یک کالا را جهت حذف انتخاب کنید.");
        }
    }

    private void handleLowStockFilter(ActionEvent e) {
        showLowStockOnly = !showLowStockOnly;
        if (showLowStockOnly) {
            view.getBtnLowStock().setText("نمایش همه کالاها");
        } else {
            view.getBtnLowStock().setText("کمبود موجودی");
        }
        updateProductTable();
    }

    private void updateCategoryFilter() {
        String selected = (String) view.getCmbCategoryFilter().getSelectedItem();

        ActionListener[] listeners = view.getCmbCategoryFilter().getActionListeners();
        for (ActionListener l : listeners) {
            view.getCmbCategoryFilter().removeActionListener(l);
        }

        view.getCmbCategoryFilter().removeAllItems();
        view.getCmbCategoryFilter().addItem("همه");

        for (Category cat : categoryService.getAllCategories()) {
            if (cat.getName() != null && !cat.getName().isBlank()) {
                view.getCmbCategoryFilter().addItem(cat.getName());
            }
        }

        if (selected != null) {
            view.getCmbCategoryFilter().setSelectedItem(selected);
        }

        for (ActionListener l : listeners) {
            view.getCmbCategoryFilter().addActionListener(l);
        }
    }

    private void updateProductTable() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        String selectedCategoryName = (String) view.getCmbCategoryFilter().getSelectedItem();
        String searchQuery = view.getTxtSearch().getText().trim().toLowerCase();

        List<Product> products = productService.getAllProducts();

        for (Product p : products) {
            Category category = categoryService.findCategoryById(p.getCategoryId());
            String catName = (category != null) ? category.getName() : "بدون دسته‌بندی";

            if (selectedCategoryName != null && !selectedCategoryName.equals("همه") && !catName.equals(selectedCategoryName)) {
                continue;
            }

            if (!searchQuery.isEmpty()) {
                boolean matchesCode = p.getCode().toLowerCase().contains(searchQuery);
                boolean matchesName = p.getName().toLowerCase().contains(searchQuery);
                if (!matchesCode && !matchesName) {
                    continue;
                }
            }

            if (showLowStockOnly && p.getStock() >= 5) {
                continue;
            }

            model.addRow(new Object[]{p.getCode(), p.getName(), p.getPrice(), p.getStock(), catName});
        }
    }

    private void populateDialogCategories(ProductDialog dialog) {
        dialog.getCmbCategory().removeAllItems();
        for (Category cat : categoryService.getAllCategories()) {
            if (cat.getName() != null && !cat.getName().isBlank()) {
                dialog.getCmbCategory().addItem(cat.getName());
            }
        }
    }

    @Override
    public void update() {
        SwingUtilities.invokeLater(() -> {
            updateCategoryFilter();
            updateProductTable();
        });
    }
}