package com.storemanagement.view;

import javax.swing.*;
import java.awt.*;

public class CustomerDialog extends JDialog {

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField phoneField;

    private JButton okButton;
    private JButton cancelButton;

    private boolean confirmed = false;

    public CustomerDialog(Frame owner, String title) {
        super(owner, title, true);
        setupUI();
    }

    private void setupUI() {

        setSize(350, 220);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        formPanel.add(new JLabel("نام:", SwingConstants.RIGHT));
        firstNameField = new JTextField();
        formPanel.add(firstNameField);

        formPanel.add(new JLabel("نام خانوادگی:", SwingConstants.RIGHT));
        lastNameField = new JTextField();
        formPanel.add(lastNameField);

        formPanel.add(new JLabel("شماره موبایل:", SwingConstants.RIGHT));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        okButton = new JButton("تایید");
        cancelButton = new JButton("انصراف");

        okButton.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        cancelButton.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);

        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public String getFirstName() {
        return firstNameField.getText().trim();
    }

    public String getLastName() {
        return lastNameField.getText().trim();
    }

    public String getPhone() {
        return phoneField.getText().trim();
    }

    public void setFirstName(String name) {
        firstNameField.setText(name);
    }

    public void setLastName(String name) {
        lastNameField.setText(name);
    }

    public void setPhone(String phone) {
        phoneField.setText(phone);
    }

    public JButton getOkButton() {
        return okButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());

            java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
            Font font = new Font("Tahoma", Font.PLAIN, 13);

            while (keys.hasMoreElements()) {
                Object key = keys.nextElement();
                Object value = UIManager.get(key);

                if (value instanceof javax.swing.plaf.FontUIResource) {
                    UIManager.put(key, font);
                }
            }

        } catch (Exception ex) {
            System.out.println("LookAndFeel Error");
        }

        SwingUtilities.invokeLater(() -> {

            CustomerDialog dialog = new CustomerDialog(null, "افزودن مشتری");
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

            dialog.setVisible(true);

            if (dialog.isConfirmed()) {
                System.out.println("نام: " + dialog.getFirstName());
                System.out.println("نام خانوادگی: " + dialog.getLastName());
                System.out.println("موبایل: " + dialog.getPhone());
            }

            System.exit(0);
        });
    }
}
