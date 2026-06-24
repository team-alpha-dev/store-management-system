package com.storemanagement.controller;

import com.storemanagement.model.Customer;
import com.storemanagement.model.Product;
import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.ProductService;
import com.storemanagement.service.OrderService;
import com.storemanagement.service.Observer;
import com.storemanagement.view.CartCheckoutView;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class CartController implements Observer {

    private final CartCheckoutView view;
    private final OrderService orderService;
    private final CustomerService customerService;
    private final ProductService productService;

    private final List<Customer> mappedCustomers = new ArrayList<>();
    private final List<Product> mappedProducts = new ArrayList<>();

    public CartController(CartCheckoutView view, OrderService orderService,
                          CustomerService customerService, ProductService productService) {
        this.view = view;
        this.orderService = orderService;
        this.customerService = customerService;
        this.productService = productService;

        this.orderService.addObserver(this);
        this.customerService.addObserver(this);
        this.productService.addObserver(this);

        initController();
        update();
    }

    private void initController() {
        if (view.getBtnAddToCart() != null) {
            view.getBtnAddToCart().addActionListener(this::handleAddToCart);
        }
        if (view.getBtnCheckout() != null) {
            view.getBtnCheckout().addActionListener(this::handleCheckout);
        }

        if (view.getBtnEditQuantity() != null) {
            view.getBtnEditQuantity().addActionListener(this::handleEditQuantity);
        }
        if (view.getBtnDeleteItem() != null) {
            view.getBtnDeleteItem().addActionListener(this::handleDeleteItem);
        }
        if (view.getBtnClearCart() != null) {
            view.getBtnClearCart().addActionListener(this::handleClearCart);
        }

        if (view.getBtnAddCustomer() != null) {
            view.getBtnAddCustomer().addActionListener(this::handleAddCustomerShortcut);
        }

        if (view.getTxtSearchCustomer() != null) {
            view.getTxtSearchCustomer().getDocument().addDocumentListener(new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) { filterCustomers(); }
                @Override
                public void removeUpdate(DocumentEvent e) { filterCustomers(); }
                @Override
                public void changedUpdate(DocumentEvent e) { filterCustomers(); }
            });
        }
    }

    private void handleAddToCart(ActionEvent e) {
        int selectedProductIdx = view.getCmbProduct().getSelectedIndex();
        if (selectedProductIdx < 0) {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک کالا انتخاب کنید.");
            return;
        }

        Product product = mappedProducts.get(selectedProductIdx);

        int quantity;
        try {
            quantity = (Integer) view.getSpnQuantity().getValue();
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(view, "تعداد کالا باید بزرگتر از صفر باشد.");
                return;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "تعداد وارد شده معتبر نیست.");
            return;
        }

        DefaultTableModel model = view.getTableModel();
        boolean itemExists = false;

        for (int i = 0; i < model.getRowCount(); i++) {
            String existingCode = (String) model.getValueAt(i, 0);
            if (existingCode.equals(product.getCode())) {
                int currentQty = (int) model.getValueAt(i, 2);
                int newQty = currentQty + quantity;
                long unitPrice = product.getPrice();

                model.setValueAt(newQty, i, 2);
                model.setValueAt((long) newQty * unitPrice, i, 4);
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            model.addRow(new Object[]{
                    product.getCode(),
                    product.getName(),
                    quantity,
                    product.getPrice(),
                    (long) quantity * product.getPrice()
            });
        }

        updateTotalAmountLive();
        view.getSpnQuantity().setValue(1);
    }

    private void handleEditQuantity(ActionEvent e) {
        JTable table = view.getCartTable();
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک ردیف از جدول انتخاب کنید.", "انتخاب ردیف", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel model = view.getTableModel();
        int currentQty = (int) model.getValueAt(selectedRow, 2);

        String input = JOptionPane.showInputDialog(view, "تعداد جدید را وارد کنید:", currentQty);
        if (input == null || input.trim().isEmpty()) return;

        try {
            int newQty = Integer.parseInt(input.trim());
            if (newQty <= 0) {
                JOptionPane.showMessageDialog(view, "تعداد باید بزرگتر از صفر باشد.");
                return;
            }

            long unitPrice = (long) model.getValueAt(selectedRow, 3);
            model.setValueAt(newQty, selectedRow, 2);
            model.setValueAt((long) newQty * unitPrice, selectedRow, 4);

            updateTotalAmountLive();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "لطفاً یک عدد صحیح و معتبر وارد کنید.", "خطای فرمت", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDeleteItem(ActionEvent e) {
        JTable table = view.getCartTable();
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا کالای مورد نظر را برای حذف انتخاب کنید.", "حذف کالا", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف این کالا از سبد خرید مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            view.getTableModel().removeRow(selectedRow);
            updateTotalAmountLive();
        }
    }

    private void handleClearCart(ActionEvent e) {
        DefaultTableModel model = view.getTableModel();
        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "سبد خرید در حال حاضر خالی است.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(view, "آیا مایلید کل سبد خرید را خالی کنید؟", "خالی کردن سبد", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            model.setRowCount(0);
            updateTotalAmountLive();
        }
    }

    private void handleAddCustomerShortcut(ActionEvent e) {
        JOptionPane.showMessageDialog(view, "برای ثبت مشتری جدید، به تب اصلی «مدیریت مشتریان» مراجعه کنید تا اطلاعات به صورت کامل ذخیره شود.", "راهنمای سیستم", JOptionPane.INFORMATION_MESSAGE);
    }

    private void filterCustomers() {
        String searchText = view.getTxtSearchCustomer().getText().trim().toLowerCase();
        view.getCmbCustomer().removeAllItems();
        mappedCustomers.clear();

        for (Customer c : customerService.getAllCustomers()) {
            String fullName = (c.getFirstName() + " " + c.getLastName()).toLowerCase();
            String phone = (c.getMobile() != null) ? c.getMobile() : "";

            if (searchText.isEmpty() || fullName.contains(searchText) || phone.contains(searchText)) {
                view.getCmbCustomer().addItem(c.getFirstName() + " " + c.getLastName());
                mappedCustomers.add(c);
            }
        }
    }

    private void updateTotalAmountLive() {
        DefaultTableModel model = view.getTableModel();
        long total = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            total += (long) model.getValueAt(i, 4);
        }
        view.getLblTotalAmount().setText("جمع کل: " + String.format("%,d", total) + " تومان");
    }

    private void handleCheckout(ActionEvent e) {
        DefaultTableModel model = view.getTableModel();
        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "سبد خرید خالی است.");
            return;
        }

        int selectedCustomerIdx = view.getCmbCustomer().getSelectedIndex();
        if (selectedCustomerIdx < 0) {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک مشتری را انتخاب کنید.");
            return;
        }

        Customer customer = mappedCustomers.get(selectedCustomerIdx);

        String orderId = "ORD-" + System.currentTimeMillis();
        String currentDate = com.storemanagement.util.DateUtils.getCurrentDateTime();
        Order newOrder = new Order(orderId, customer.getId(), currentDate);

        for (int i = 0; i < model.getRowCount(); i++) {
            String pCode = (String) model.getValueAt(i, 0);
            String pName = (String) model.getValueAt(i, 1);
            int qty = (int) model.getValueAt(i, 2);
            long unitPrice = (long) model.getValueAt(i, 3);

            OrderItem item = new OrderItem(pCode, pName, qty, unitPrice);
            newOrder.addItem(item);
        }

        try {
            orderService.createOrder(newOrder);

            JOptionPane.showMessageDialog(view, "فاکتور برای مشتری " + customer.getFirstName() + " " + customer.getLastName() + " با موفقیت تسویه شد.");
            model.setRowCount(0);
            updateTotalAmountLive();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "خطا در فرآیند ثبت فاکتور: " + ex.getMessage(), "خطای سیستم", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void update() {
        view.getCmbProduct().removeAllItems();
        mappedProducts.clear();
        for (Product p : productService.getAllProducts()) {
            view.getCmbProduct().addItem(p.getName() + " (" + p.getCode() + ")");
            mappedProducts.add(p);
        }

        filterCustomers();
    }
}