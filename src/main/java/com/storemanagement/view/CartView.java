package com.storemanagement.view;

import com.storemanagement.model.OrderItem;
import com.storemanagement.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CartView extends JPanel {

    public interface CartViewListener {
        void onSearchProduct(String query);
        void onAddToCart(String productCode);
        void onUpdateQuantity(String productCode, int newQuantity);
        void onRemoveFromCart(String productCode);
        void onCheckout();
    }

    private JTextField searchProductField;
    private JButton searchProductButton;
    private JButton checkoutButton;
    private JTable productTable;
    private JTable cartTable;
    private DefaultTableModel productTableModel;
    private DefaultTableModel cartTableModel;
    private JLabel totalLabel;
    private CartViewListener listener;

    public CartView() {
        initUI();
    }

    public void setListener(CartViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("جستجوی کالا:"));
        searchProductField = new JTextField(15);
        searchPanel.add(searchProductField);
        searchProductButton = new JButton("جستجو");
        searchPanel.add(searchProductButton);
        add(searchPanel, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        productTableModel = new DefaultTableModel(new Object[]{"کد", "نام", "قیمت", "موجودی"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        productTable = new JTable(productTableModel);
        productTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane productScroll = new JScrollPane(productTable);

        JPanel productPanel = new JPanel(new BorderLayout());
        productPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        productPanel.add(new JLabel("نتایج جستجو"), BorderLayout.NORTH);
        productPanel.add(productScroll, BorderLayout.CENTER);
        JButton addToCartButton = new JButton("افزودن به سبد");
        productPanel.add(addToCartButton, BorderLayout.SOUTH);

        cartTableModel = new DefaultTableModel(new Object[]{"کد", "نام", "تعداد", "قیمت واحد", "قیمت کل"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2;
            }
        };
        cartTable = new JTable(cartTableModel);
        cartTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane cartScroll = new JScrollPane(cartTable);

        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        cartPanel.add(new JLabel("سبد خرید"), BorderLayout.NORTH);
        cartPanel.add(cartScroll, BorderLayout.CENTER);

        JPanel cartBottomPanel = new JPanel(new BorderLayout());
        totalLabel = new JLabel("جمع کل: ۰ ریال");
        cartBottomPanel.add(totalLabel, BorderLayout.WEST);
        JButton removeButton = new JButton("حذف از سبد");
        cartBottomPanel.add(removeButton, BorderLayout.EAST);
        cartPanel.add(cartBottomPanel, BorderLayout.SOUTH);

        splitPane.setLeftComponent(productPanel);
        splitPane.setRightComponent(cartPanel);
        splitPane.setDividerLocation(500);
        add(splitPane, BorderLayout.CENTER);

        checkoutButton = new JButton("تسویه");
        add(checkoutButton, BorderLayout.SOUTH);

        searchProductButton.addActionListener(e -> {
            if (listener != null) {
                listener.onSearchProduct(searchProductField.getText().trim());
            }
        });

        addToCartButton.addActionListener(e -> {
            int row = productTable.getSelectedRow();
            if (row >= 0 && listener != null) {
                String code = (String) productTableModel.getValueAt(row, 0);
                listener.onAddToCart(code);
            }
        });

        removeButton.addActionListener(e -> {
            int row = cartTable.getSelectedRow();
            if (row >= 0 && listener != null) {
                String code = (String) cartTableModel.getValueAt(row, 0);
                listener.onRemoveFromCart(code);
            }
        });

        cartTableModel.addTableModelListener(e -> {
            int row = e.getFirstRow();
            int col = e.getColumn();
            if (col == 2 && listener != null && row >= 0) {
                String code = (String) cartTableModel.getValueAt(row, 0);
                try {
                    int qty = Integer.parseInt(cartTableModel.getValueAt(row, 2).toString());
                    listener.onUpdateQuantity(code, qty);
                } catch (NumberFormatException ignored) {
                }
            }
        });

        checkoutButton.addActionListener(e -> {
            if (listener != null) {
                listener.onCheckout();
            }
        });
    }

    public void updateProductSearchResult(List<Product> products) {
        productTableModel.setRowCount(0);
        for (Product p : products) {
            productTableModel.addRow(new Object[]{
                    p.getCode(),
                    p.getName(),
                    p.getPrice(),
                    p.getStock()
            });
        }
    }

    public void updateCartItems(List<OrderItem> items) {
        cartTableModel.setRowCount(0);
        for (OrderItem item : items) {
            cartTableModel.addRow(new Object[]{
                    item.getProductId(),
                    item.getProductName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getTotalPrice()
            });
        }
    }

    public void setTotalAmount(long total) {
        totalLabel.setText(String.format("جمع کل: %,d ریال", total));
    }

    public void clearCart() {
        cartTableModel.setRowCount(0);
        totalLabel.setText("جمع کل: ۰ ریال");
    }
}
