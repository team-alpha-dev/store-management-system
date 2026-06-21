package com.storemanagement.view;

import javax.swing.*;
import java.awt.*;

public class CategoryDialog extends JDialog {

    private JTextField txtName;
    private JButton btnOk;
    private JButton btnCancel;

    private boolean confirmed = false;

    public CategoryDialog(Frame owner, String title) {
        super(owner, title, true);

        setLayout(new BorderLayout());
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));

        panel.add(new JLabel("نام دسته‌بندی:"));
        txtName = new JTextField();
        panel.add(txtName);

        add(panel, BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        btnOk = new JButton("تایید");
        btnCancel = new JButton("انصراف");

        buttons.add(btnOk);
        buttons.add(btnCancel);

        add(buttons, BorderLayout.SOUTH);

        btnOk.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        setSize(300, 150);
        setLocationRelativeTo(owner);
    }

    public JTextField getTxtName() {
        return txtName;
    }

    public JButton getBtnOk() {
        return btnOk;
    }

    public JButton getBtnCancel() {
        return btnCancel;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
