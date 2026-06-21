package com.storemanagement.controller;

import com.storemanagement.model.Product;
import com.storemanagement.service.Observer;
import com.storemanagement.service.ProductService;
import com.storemanagement.view.ProductDialog;
import com.storemanagement.view.ProductsView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductController implements Observer {

    private final ProductsView view;
    private final ProductService service;

    public ProductController(ProductsView view, ProductService service) {
        this.view = view;
        this.service = service;

        service.addObserver(this);

        initController();
        loadProducts();
    }

    private void initController() {

        view.getBtnAdd().addActionListener(e -> addProduct());
        view.getBtnEdit().addActionListener(e -> editProduct());
        view.getBtnDelete().addActionListener(e -> deleteProduct());
        view.getBtnRefresh().addActionListener(e -> loadProducts());
    }

    private void loadProducts() {

        List<Product> products = service.getAllProducts();

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        for (Product p : products) {
            model.addRow(new Object[]{
                    p.getCode(),
                    p.getName(),
                    p.getPrice(),
                    p.getStock(),
                    p.getCategoryId()
            });
        }
    }

    private void addProduct() {

        ProductDialog dialog = new ProductDialog(getFrame(), "افزودن کالا");
        dialog.setVisible(true);

        if (!dialog.isConfirmed()) return;

        try {

            String code = dialog.getTxtCode().getText();
            String name = dialog.getTxtName().getText();
            long price = Long.parseLong(dialog.getTxtPrice().getText());
            int stock = (Integer) dialog.getSpnStock().getValue();
            String category = (String) dialog.getCmbCategory().getSelectedItem();

            Product product = new Product(code, name, price, stock, category);

            service.createProduct(product);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }

    private void editProduct() {

        int row = view.getProductTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "یک کالا انتخاب کنید");
            return;
        }

        DefaultTableModel model = view.getTableModel();

        String code = model.getValueAt(row, 0).toString();
        String name = model.getValueAt(row, 1).toString();
        long price = Long.parseLong(model.getValueAt(row, 2).toString());
        int stock = Integer.parseInt(model.getValueAt(row, 3).toString());
        String category = model.getValueAt(row, 4).toString();

        ProductDialog dialog = new ProductDialog(getFrame(), "ویرایش کالا");

        dialog.getTxtCode().setText(code);
        dialog.getTxtCode().setEnabled(false);
        dialog.getTxtName().setText(name);
        dialog.getTxtPrice().setText(String.valueOf(price));
        dialog.getSpnStock().setValue(stock);
        dialog.getCmbCategory().setSelectedItem(category);

        dialog.setVisible(true);

        if (!dialog.isConfirmed()) return;

        try {

            long newPrice = Long.parseLong(dialog.getTxtPrice().getText());
            int newStock = (Integer) dialog.getSpnStock().getValue();
            String newCategory = (String) dialog.getCmbCategory().getSelectedItem();

            Product updated = new Product(code, name, newPrice, newStock, newCategory);

            service.updateProduct(updated);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }
    }

    private void deleteProduct() {

        int row = view.getProductTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "یک کالا انتخاب کنید");
            return;
        }

        String code = view.getTableModel().getValueAt(row, 0).toString();

        service.removeProduct(code);
    }

    private Frame getFrame() {
        Window window = SwingUtilities.getWindowAncestor(view);
        if (window instanceof Frame) return (Frame) window;
        return null;
    }

    @Override
    public void update() {
        loadProducts();
    }
}
