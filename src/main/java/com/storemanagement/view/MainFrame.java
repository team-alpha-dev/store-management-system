package com.storemanagement.view;

import com.storemanagement.controller.ProductController;
import com.storemanagement.controller.CustomerController;
import com.storemanagement.controller.CategoryController;

import com.storemanagement.repository.CategoryRepository;
import com.storemanagement.repository.CustomerRepository;
import com.storemanagement.repository.OrderRepository;
import com.storemanagement.repository.ProductRepository;
import com.storemanagement.service.CartService;
import com.storemanagement.service.CategoryService;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.OrderService;
import com.storemanagement.service.ProductService;

import javax.swing.*;
import java.awt.*;

// Import FlatLaf
import com.formdev.flatlaf.themes.FlatMacLightLaf;

public class MainFrame extends JFrame {

    // Views
    private CartCheckoutView cartCheckoutView;
    private ProductsView productsView;
    private CustomersView customersView;
    private CategoriesView categoriesView;
    // Add other views here as needed

    // Controllers
   // private CartCheckoutController cartCheckoutController;
    private ProductController productController;
    private CustomerController customerController;
    private CategoryController categoryController;
    // Add other controllers here if needed

    // Repositories
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final CategoryRepository categoryRepository;

    // Services
    private final CustomerService customerService;
    private final ProductService productService;
    private final CartService cartService;
    private final OrderService orderService;
    private final CategoryService categoryService;

    public MainFrame() {
        super("Store Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Initialize Repositories
        customerRepository = new CustomerRepository();
        productRepository = new ProductRepository();
        orderRepository = new OrderRepository();
        categoryRepository = new CategoryRepository();

        // Initialize Services
        customerService = new CustomerService(customerRepository);
        productService = new ProductService(productRepository);
        cartService = new CartService(productRepository);
        orderService = new OrderService(orderRepository);
        categoryService = new CategoryService(categoryRepository);

        // Initialize Views
        cartCheckoutView = new CartCheckoutView();
        productsView = new ProductsView();
        customersView = new CustomersView();
        categoriesView = new CategoriesView();
        // Initialize other views here

        // Create JTabbedPane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Add tabs for each view
        tabbedPane.addTab("سبد خرید و تسویه", cartCheckoutView);
        tabbedPane.addTab("کالا ها", productsView);
        tabbedPane.addTab("مشتری ها", customersView);
        tabbedPane.addTab("دسته بندی ها", categoriesView);
        // Add other tabs here

        // Set tab placement to top
        tabbedPane.setTabPlacement(JTabbedPane.TOP);

        add(tabbedPane, BorderLayout.CENTER);

        // Initialize Controllers
        //cartCheckoutController = new CartCheckoutController(cartCheckoutView, customerService, cartService, orderService);
        // Initialize other controllers
        // productController = new ProductController(productsView, productService, categoryService); // Example
        // customerController = new CustomerController(customersView, customerService); // Example
        // categoryController = new CategoryController(categoriesView, categoryService); // Example

    }

    public static void main(String[] args) {
        // Apply FlatLaf Look and Feel
        try {
            UIManager.setLookAndFeel(new FlatMacLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("FlatLaf Look and Feel is not supported!");
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
