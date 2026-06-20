package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;

public class CategoryDialog extends JDialog {

    private JTextField txtName;
    private JButton btnOk;
    private JButton btnCancel;

    public CategoryDialog(Frame owner, String title) {
        super(owner, title, true);
        setSize(350, 180);
        setLocationRelativeTo(owner);
        setResizable(false);
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JLabel lblName = new JLabel("نام دسته‌بندی جدید:");
        lblName.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(lblName);

        txtName = new JTextField();
        txtName.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(txtName);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnOk = new JButton("تایید");
        btnCancel = new JButton("انصراف");

        buttonPanel.add(btnOk);
        buttonPanel.add(btnCancel);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public JTextField getTxtName() { return txtName; }
    public JButton getBtnOk() { return btnOk; }
    public JButton getBtnCancel() { return btnCancel; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        CategoryDialog dialog = new CategoryDialog(null, "Input");
        dialog.setVisible(true);
        System.exit(0);
    }
}
