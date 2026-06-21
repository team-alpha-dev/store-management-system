package com.storemanagement.Controller;

import com.storemanagement.model.Customer;
import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;
import com.storemanagement.model.Product;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.OrderService;
import com.storemanagement.service.ProductService;
import com.storemanagement.util.PdfUtil;
import com.storemanagement.view.CartCheckoutView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CartController {
    private final CartCheckoutView view;
    private final CustomerService customerService;
    private final ProductService productService;
    private final OrderService orderService;

    private Order currentOrder;

    public CartController(CartCheckoutView view, CustomerService customerService, ProductService productService, OrderService orderService) {
        this.view = view;
        this.customerService = customerService;
        this.productService = productService;
        this.orderService = orderService;

        initOrder();
        initController();
        loadDropdownData();
    }

    private void initOrder() {
        currentOrder = new Order();
        currentOrder.setId("ORD-" + System.currentTimeMillis());
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        currentOrder.setOrderDate(dtf.format(LocalDateTime.now()));
    }

    private void initController() {
        view.getBtnAddToCart().addActionListener(this::handleAddToCart);
        view.getBtnCheckout().addActionListener(this::handleCheckout);
        view.getBtnClearCart().addActionListener(e -> clearCart());
    }

    // این متد مشتری‌ها و کالاها را در ComboBox نمایش می‌دهد
    public void loadDropdownData() {
        JComboBox<String> cmbCustomer = view.getCmbCustomer();
        cmbCustomer.removeAllItems();
        for (Customer c : customerService.getAllCustomers()) {
            cmbCustomer.addItem(c.getFirstName() + " " + c.getLastName() + " - " + c.getId());
        }

        JComboBox<String> cmbProduct = view.getCmbProduct();
        cmbProduct.removeAllItems();
        for (Product p : productService.getAllProducts()) {
            cmbProduct.addItem(p.getName() + " - " + p.getCode());
        }
    }

    private void handleAddToCart(ActionEvent e) {
        String selectedProductStr = (String) view.getCmbProduct().getSelectedItem();
        if (selectedProductStr == null) return;

        String productCode = selectedProductStr.split(" - ")[1];
        Product selectedProduct = productService.getAllProducts().stream()
                .filter(p -> p.getCode().equals(productCode))
                .findFirst().orElse(null);

        if (selectedProduct != null) {
            int quantity = (Integer) view.getSpnQuantity().getValue();
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(view, "تعداد کالا باید بیشتر از صفر باشد.");
                return;
            }
            if (quantity > selectedProduct.getStock()) {
                JOptionPane.showMessageDialog(view, "موجودی کالا در انبار کافی نیست!");
                return;
            }

            OrderItem item = new OrderItem(selectedProduct.getCode(), selectedProduct.getName(), quantity, selectedProduct.getPrice());
            currentOrder.addItem(item);
            updateCartView();
        }
    }

    private void handleCheckout(ActionEvent e) {
        if (currentOrder.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(view, "سبد خرید شما خالی است.");
            return;
        }

        String selectedCustomerStr = (String) view.getCmbCustomer().getSelectedItem();
        if (selectedCustomerStr == null) {
            JOptionPane.showMessageDialog(view, "لطفاً یک مشتری را انتخاب کنید.");
            return;
        }

        String customerId = selectedCustomerStr.split(" - ")[1];
        currentOrder.setCustomerId(customerId);

        try {
            // ذخیره سفارش در دیتابیس (JSON)
            orderService.createOrder(currentOrder);

            JOptionPane.showMessageDialog(view, "سفارش با موفقیت ثبت شد.");

            // امتیاز مثبت: چاپ فاکتور PDF
            int printConfirm = JOptionPane.showConfirmDialog(view, "آیا مایل به دریافت فاکتور PDF هستید؟", "چاپ فاکتور", JOptionPane.YES_NO_OPTION);
            if (printConfirm == JOptionPane.YES_OPTION) {
                PdfUtil.exportOrderToPdf(currentOrder);
            }

            clearCart();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "خطا در ثبت سفارش", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearCart() {
        initOrder();
        updateCartView();
    }

    private void updateCartView() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        for (OrderItem item : currentOrder.getItems()) {
            model.addRow(new Object[]{item.getProductId(), item.getProductName(), item.getQuantity(), item.getUnitPrice(), item.getTotalPrice()});
        }
        view.getLblTotalAmount().setText("جمع کل: " + currentOrder.getTotalAmount() + " ریال");
    }
}