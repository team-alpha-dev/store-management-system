package com.storemanagement.view;
import javax.swing.*;
import java.awt.*;

public class CustomerDialog extends JDialog {
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField addressField;
    private JButton okButton;
    private JButton cancelButton;

    public CustomerDialog(Frame owner, String title) {
        super(owner, title, true);
        setupUI();
    }

    private void setupUI() {
        setSize(350, 250);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(10, 10));


        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        formPanel.add(new JLabel("نام و نام خانوادگی:", SwingConstants.RIGHT));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("شماره موبایل:", SwingConstants.RIGHT));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("آدرس:", SwingConstants.RIGHT));
        addressField = new JTextField();
        formPanel.add(addressField);

        add(formPanel, BorderLayout.CENTER);


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        okButton = new JButton("تایید");
        cancelButton = new JButton("انصراف");
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);


        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    }


    public JTextField getNameField() { return nameField; }
    public JTextField getPhoneField() { return phoneField; }
    public JTextField getAddressField() { return addressField; }
    public JButton getOkButton() { return okButton; }
    public JButton getCancelButton() { return cancelButton; }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());


            java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
            Font font = new Font("Tahoma", Font.PLAIN, 12);
            while (keys.hasMoreElements()) {
                Object key = keys.nextElement();
                Object value = UIManager.get(key);
                if (value instanceof javax.swing.plaf.FontUIResource) {
                    UIManager.put(key, font);
                }
            }
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }


        SwingUtilities.invokeLater(() -> {
            CustomerDialog dialog = new CustomerDialog(null, "Input");
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
            System.exit(0);
        });
    }

}
