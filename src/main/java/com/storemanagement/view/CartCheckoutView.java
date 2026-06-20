package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CartCheckoutView extends JPanel {

    private JComboBox<String> cmbCustomer;
    private JComboBox<String> cmbProduct;
    private JSpinner spnQuantity;
    private JButton btnAddToCart;
    private JTable cartTable;
    private DefaultTableModel tableModel;
    private JLabel lblTotalAmount;
    private JButton btnCheckout;
    private JButton btnClearCart;

    public CartCheckoutView() {
        setLayout(new BorderLayout(10, 10));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        initTopPanel();
        initTable();
        initBottomPanel();
    }

    private void initTopPanel() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        topPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.setBorder(BorderFactory.createTitledBorder("افزودن به سبد خرید"));

        topPanel.add(new JLabel("مشتری:"));
        cmbCustomer = new JComboBox<>();
        cmbCustomer.setPreferredSize(new Dimension(150, 30));
        cmbCustomer.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(cmbCustomer);

        topPanel.add(new JLabel("کالا:"));
        cmbProduct = new JComboBox<>();
        cmbProduct.setPreferredSize(new Dimension(150, 30));
        cmbProduct.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(cmbProduct);

        topPanel.add(new JLabel("تعداد:"));
        spnQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        spnQuantity.setPreferredSize(new Dimension(70, 30));
        spnQuantity.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(spnQuantity);

        btnAddToCart = new JButton("افزودن به سبد");
        btnAddToCart.setBackground(new Color(52, 152, 219));
        btnAddToCart.setForeground(Color.WHITE);
        topPanel.add(btnAddToCart);

        add(topPanel, BorderLayout.NORTH);
    }

    private void initTable() {
        String[] columns = {"کد کالا", "نام کالا", "تعداد", "قیمت واحد", "قیمت کل"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cartTable = new JTable(tableModel);
        cartTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        cartTable.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(cartTable);
        scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        infoPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        lblTotalAmount = new JLabel("مبلغ کل: ۰ ریال");
        lblTotalAmount.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTotalAmount.setForeground(new Color(39, 174, 96));
        infoPanel.add(lblTotalAmount);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnCheckout = new JButton("تسویه حساب");
        btnCheckout.setBackground(new Color(46, 204, 113));
        btnCheckout.setForeground(Color.WHITE);

        btnClearCart = new JButton("خالی کردن سبد");
        btnClearCart.setBackground(new Color(231, 76, 60));
        btnClearCart.setForeground(Color.WHITE);

        buttonPanel.add(btnCheckout);
        buttonPanel.add(btnClearCart);

        bottomPanel.add(infoPanel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public JComboBox<String> getCmbCustomer() { return cmbCustomer; }
    public JComboBox<String> getCmbProduct() { return cmbProduct; }
    public JSpinner getSpnQuantity() { return spnQuantity; }
    public JButton getBtnAddToCart() { return btnAddToCart; }
    public JTable getCartTable() { return cartTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JLabel getLblTotalAmount() { return lblTotalAmount; }
    public JButton getBtnCheckout() { return btnCheckout; }
    public JButton getBtnClearCart() { return btnClearCart; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        JFrame frame = new JFrame("تست سبد خرید");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 500);
        frame.setLocationRelativeTo(null);
        frame.add(new CartCheckoutView());
        frame.setVisible(true);
    }
}
