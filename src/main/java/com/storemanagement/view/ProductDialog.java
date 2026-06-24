package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;

public class ProductDialog extends JDialog {

    private JTextField txtCode;
    private JTextField txtName;
    private JTextField txtPrice;
    private JSpinner spnStock;
    private JComboBox<String> cmbCategory;
    private JButton btnOk;
    private JButton btnCancel;

    public ProductDialog(Frame owner, String title) {
        super(owner, title, true);
        setSize(400, 350);
        setLocationRelativeTo(owner);
        setResizable(false);
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        formPanel.add(new JLabel("کد کالا:"));
        txtCode = new JTextField();
        txtCode.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(txtCode);

        formPanel.add(new JLabel("نام کالا:"));
        txtName = new JTextField();
        txtName.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(txtName);

        formPanel.add(new JLabel("قیمت (ریال):"));
        txtPrice = new JTextField();
        txtPrice.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("موجودی:"));
        spnStock = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        spnStock.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(spnStock);

        formPanel.add(new JLabel("دسته‌بندی:"));
        cmbCategory = new JComboBox<>();
        cmbCategory.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(cmbCategory);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnOk = new JButton("تایید");
        btnCancel = new JButton("انصراف");

        buttonPanel.add(btnOk);
        buttonPanel.add(btnCancel);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JTextField getTxtCode() { return txtCode; }
    public JTextField getTxtName() { return txtName; }
    public JTextField getTxtPrice() { return txtPrice; }
    public JSpinner getSpnStock() { return spnStock; }
    public JComboBox<String> getCmbCategory() { return cmbCategory; }
    public JButton getBtnOk() { return btnOk; }
    public JButton getBtnCancel() { return btnCancel; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        ProductDialog dialog = new ProductDialog(null, "افزودن کالای جدید");
        dialog.setVisible(true);
        System.exit(0);
    }
}

