package com.storemanagement.view;

import javax.swing.*;
import java.awt.*;

public class CategoryDialog extends JDialog {

    private JTextArea txtName;
    private JButton btnOk;
    private JButton btnCancel;

    public CategoryDialog(Frame owner, String title) {
        super(owner, title, true);
        initializeUI();
    }

    private void initializeUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel formPanel = new JPanel(new BorderLayout(8, 8));
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JLabel lblName = new JLabel("نام دسته‌بندی:");
        lblName.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblName.setHorizontalAlignment(SwingConstants.RIGHT);


        txtName = new JTextArea();
        txtName.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtName.setLineWrap(true);
        txtName.setWrapStyleWord(true);
        txtName.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6)); // فاصله متن از لبه‌های باکس

        JScrollPane scrollPane = new JScrollPane(txtName);
        scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        formPanel.add(lblName, BorderLayout.NORTH);
        formPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnOk = new JButton("تایید");
        btnCancel = new JButton("انصراف");

        btnOk.setBackground(new Color(46, 204, 113));
        btnOk.setForeground(Color.WHITE);
        btnOk.setFocusPainted(false);
        btnOk.setPreferredSize(new Dimension(85, 32));
        btnOk.setFont(new Font("Tahoma", Font.BOLD, 13));

        btnCancel.setBackground(new Color(149, 165, 166));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);
        btnCancel.setPreferredSize(new Dimension(85, 32));
        btnCancel.setFont(new Font("Tahoma", Font.PLAIN, 13));

        buttonPanel.add(btnOk);
        buttonPanel.add(btnCancel);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        pack(); // تنظیم خودکار سایز دیالوگ بر اساس محتویات
        setResizable(false);
        setLocationRelativeTo(getParent());
    }


    public JTextArea getTxtName() {
        return txtName;
    }

    public JButton getBtnOk() {
        return btnOk;
    }

    public JButton getBtnCancel() {
        return btnCancel;
    }
}