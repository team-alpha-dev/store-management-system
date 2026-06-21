package com.storemanagement;

import com.formdev.flatlaf.FlatLightLaf;
import com.storemanagement.view.*;

import javax.swing.*;
import java.awt.*;

public class AppTestRun {

    private static void openFrame(String title, JPanel panel) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        frame.add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {

        try {
            FlatLightLaf.setup();
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {

            JFrame launcherFrame = new JFrame("UI Test Launcher");
            launcherFrame.setSize(400, 500);
            launcherFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            launcherFrame.setLocationRelativeTo(null);
            launcherFrame.setLayout(new BorderLayout());
            launcherFrame.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

            String[] views = {
                    "MainFrame (کل برنامه)",
                    "ProductsView",
                    "CustomersView",
                    "CategoriesView",
                    "CartView",
                    "CartCheckoutView",
                    "ReportsView",
                    "PurchaseHistoryView",
                    "OrderHistoryView"
            };

            JList<String> list = new JList<>(views);
            list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

            JButton openButton = new JButton("باز کردن");

            openButton.addActionListener(e -> {
                String selected = list.getSelectedValue();
                if (selected == null) return;

                switch (selected) {
                    case "MainFrame (کل برنامه)":
                        new MainFrame().setVisible(true);
                        break;
                    case "ProductsView":
                        openFrame("Products", new ProductsView());
                        break;
                    case "CustomersView":
                        openFrame("Customers", new CustomersView());
                        break;
                    case "CategoriesView":
                        openFrame("Categories", new CategoriesView());
                        break;
                    case "CartView":
                        openFrame("Cart", new CartView());
                        break;
                    case "CartCheckoutView":
                        openFrame("Checkout", new CartCheckoutView());
                        break;
                    case "ReportsView":
                        openFrame("Reports", new ReportsView());
                        break;
                    case "PurchaseHistoryView":
                        openFrame("Purchase History", new PurchaseHistoryView());
                        break;
                    case "OrderHistoryView":
                        openFrame("Order History", new OrderHistoryView());
                        break;
                }
            });

            launcherFrame.add(new JScrollPane(list), BorderLayout.CENTER);
            launcherFrame.add(openButton, BorderLayout.SOUTH);

            launcherFrame.setVisible(true);
        });
    }
}
