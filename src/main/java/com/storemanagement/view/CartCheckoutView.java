package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CartCheckoutView extends JPanel {

    private JComboBox<String> cmbCustomer;
    private JTextField txtSearchCustomer;
    private JButton btnAddCustomer;

    private JComboBox<String> cmbProduct;
    private JSpinner spnQuantity;
    private JButton btnAddToCart;

    private JTable cartTable;
    private DefaultTableModel tableModel;
    private JLabel lblTotalAmount;

    private JButton btnEditQuantity;
    private JButton btnDeleteItem;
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
        topPanel.setBorder(BorderFactory.createTitledBorder("اطلاعات خرید و انتخاب مشتری"));

        // بخش مدیریت و جستجوی مشتری
        topPanel.add(new JLabel("جستجوی مشتری:"));
        txtSearchCustomer = new JTextField(12);
        txtSearchCustomer.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(txtSearchCustomer);

        topPanel.add(new JLabel("مشتری:"));
        cmbCustomer = new JComboBox<>();
        cmbCustomer.setPreferredSize(new Dimension(160, 30));
        cmbCustomer.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(cmbCustomer);

        btnAddCustomer = new JButton("+ مشتری جدید");
        btnAddCustomer.setBackground(new Color(52, 152, 219));
        btnAddCustomer.setForeground(Color.WHITE);
        topPanel.add(btnAddCustomer);

        JSeparator separator = new JSeparator(JSeparator.VERTICAL);
        separator.setPreferredSize(new Dimension(5, 30));
        topPanel.add(separator);

        topPanel.add(new JLabel("کالا:"));
        cmbProduct = new JComboBox<>();
        cmbProduct.setPreferredSize(new Dimension(160, 30));
        cmbProduct.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(cmbProduct);

        topPanel.add(new JLabel("تعداد:"));
        spnQuantity = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        spnQuantity.setPreferredSize(new Dimension(60, 30));
        topPanel.add(spnQuantity);

        btnAddToCart = new JButton("افزودن به سبد");
        btnAddToCart.setBackground(new Color(46, 204, 113));
        btnAddToCart.setForeground(Color.WHITE);
        topPanel.add(btnAddToCart);

        add(topPanel, BorderLayout.NORTH);
    }

    private void initTable() {
        String[] columns = {"کد کالا", "نام کالا", "تعداد", "قیمت واحد (ریال)", "قیمت کل (ریال)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cartTable = new JTable(tableModel);
        cartTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        cartTable.setRowHeight(30);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < cartTable.getColumnCount(); i++) {
            cartTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        add(new JScrollPane(cartTable), BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        infoPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        lblTotalAmount = new JLabel("جمع کل: ۰ ریال");
        lblTotalAmount.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblTotalAmount.setForeground(new Color(44, 62, 80));
        infoPanel.add(lblTotalAmount);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnEditQuantity = new JButton("ویرایش تعداد");

        btnDeleteItem = new JButton("حذف قلم");
        btnDeleteItem.setBackground(new Color(230, 126, 34));
        btnDeleteItem.setForeground(Color.WHITE);

        btnCheckout = new JButton("ثبت نهایی و تسویه");
        btnCheckout.setBackground(new Color(39, 174, 96));
        btnCheckout.setForeground(Color.WHITE);

        btnClearCart = new JButton("خالی کردن سبد");
        btnClearCart.setBackground(new Color(231, 76, 60));
        btnClearCart.setForeground(Color.WHITE);

        buttonPanel.add(btnEditQuantity);
        buttonPanel.add(btnDeleteItem);
        buttonPanel.add(btnCheckout);
        buttonPanel.add(btnClearCart);

        bottomPanel.add(infoPanel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public JComboBox<String> getCmbCustomer() { return cmbCustomer; }
    public JTextField getTxtSearchCustomer() { return txtSearchCustomer; }
    public JButton getBtnAddCustomer() { return btnAddCustomer; }
    public JComboBox<String> getCmbProduct() { return cmbProduct; }
    public JSpinner getSpnQuantity() { return spnQuantity; }
    public JButton getBtnAddToCart() { return btnAddToCart; }
    public JTable getCartTable() { return cartTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JLabel getLblTotalAmount() { return lblTotalAmount; }
    public JButton getBtnCheckout() { return btnCheckout; }
    public JButton getBtnClearCart() { return btnClearCart; }
    public JButton getBtnEditQuantity() { return btnEditQuantity; }
    public JButton getBtnDeleteItem() { return btnDeleteItem; }
}