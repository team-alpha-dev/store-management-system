package com.storemanagement.FinalTest;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.storemanagement.view.CustomersView;
import com.storemanagement.view.ProductsView;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTabbedPane tabbedPane;
    private ProductsView productsView;
    private CustomersView customersView;

    public MainFrame() {
        setTitle("سامانه مدیریت فروشگاه");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);

        initUI();
        setupMenuBar();
    }
    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // ایجاد یک منو برای تنظیمات ظاهر
        JMenu settingsMenu = new JMenu("تنظیمات پوسته");

        // آیتم منو برای حالت شب / روز
        JMenuItem toggleThemeItem = new JMenuItem("🌙 تغییر حالت شب / روز");

        toggleThemeItem.addActionListener(e -> {
            try {
                // بررسی تم فعلی و سوئیچ به تم دیگر
                if (UIManager.getLookAndFeel() instanceof FlatLightLaf) {
                    UIManager.setLookAndFeel(new FlatDarkLaf());
                } else {
                    UIManager.setLookAndFeel(new FlatLightLaf());
                }

                // ⚡ دستور جادویی: کل تب‌ها، دیالوگ‌ها و کامپوننت‌های برنامه در لحظه دارک/لایت می‌شوند
                FlatLaf.updateUI();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "خطا در تغییر پوسته: " + ex.getMessage());
            }
        });

        settingsMenu.add(toggleThemeItem);
        menuBar.add(settingsMenu);
        setJMenuBar(menuBar);
    }



    private void initUI() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        productsView = new ProductsView();
        customersView = new CustomersView();

        tabbedPane.addTab("کالاها", productsView);
        tabbedPane.addTab("مشتریان", customersView);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public JTabbedPane getTabbedPane() { return tabbedPane; }
    public ProductsView getProductsView() { return productsView; }
    public CustomersView getCustomersView() { return customersView; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
