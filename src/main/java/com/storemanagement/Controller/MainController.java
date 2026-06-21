package com.storemanagement.Controller;

import com.storemanagement.repository.*;
import com.storemanagement.service.*;
import com.storemanagement.view.*;

import javax.swing.*;

public class MainController {
    public static void main(String[] args) {

        CategoryRepository categoryRepo = new CategoryRepository();
        ProductRepository productRepo = new ProductRepository();
        CustomerRepository customerRepo = new CustomerRepository();
        OrderRepository orderRepo = new OrderRepository();


        CategoryService categoryService = new CategoryService(categoryRepo);
        ProductService productService = new ProductService(productRepo);
        CustomerService customerService = new CustomerService(customerRepo);
        OrderService orderService = new OrderService(orderRepo);


        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            CategoriesView categoriesView = new CategoriesView();
            CartCheckoutView cartView = new CartCheckoutView();
            ReportsView reportsView = new ReportsView();


            JTabbedPane tabbedPane = mainFrame.getTabbedPane();
            tabbedPane.insertTab("دسته‌بندی‌ها", null, categoriesView, null, 0);
            tabbedPane.addTab("سبد خرید و تسویه", cartView);
            tabbedPane.addTab("گزارش‌ها", reportsView);


            new CategoryController(categoriesView, categoryService);
            new CustomerController(mainFrame.getCustomersView(), customerService);
            new CartController(cartView, customerService, productService, orderService);


            mainFrame.setVisible(true);
        });
    }
}
