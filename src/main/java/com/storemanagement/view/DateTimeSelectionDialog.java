package com.storemanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DateTimeSelectionDialog extends JDialog {
    private JTable table;
    private DefaultTableModel tableModel;
    private String selectedDateTime = null;
    private JButton btnSelect;
    private JButton btnCancel;

    public DateTimeSelectionDialog(Frame owner, String title, List<String> availableDateTimes) {
        super(owner, title, true);
        initUI(availableDateTimes);
    }

    private void initUI(List<String> availableDateTimes) {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setSize(450, 350);
        setLocationRelativeTo(getOwner());

        String[] columns = {"ردیف", "تاریخ و ساعت موجود در سیستم"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        int rowNum = 1;
        for (String dt : availableDateTimes) {
            tableModel.addRow(new Object[]{rowNum++, dt});
        }

        table = new JTable(tableModel);
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        table.setRowHeight(28);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("لطفاً یک زمان را انتخاب کنید"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnSelect = new JButton("انتخاب و تایید");
        btnSelect.setBackground(new Color(46, 204, 113));
        btnSelect.setForeground(Color.WHITE);

        btnCancel = new JButton("انصراف");
        btnCancel.setBackground(new Color(231, 76, 60));
        btnCancel.setForeground(Color.WHITE);

        bottomPanel.add(btnSelect);
        bottomPanel.add(btnCancel);
        add(bottomPanel, BorderLayout.SOUTH);

        btnSelect.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedDateTime = (String) tableModel.getValueAt(row, 1);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک سطر را از جدول انتخاب کنید.", "توجه", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnCancel.addActionListener(e -> dispose());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    btnSelect.doClick();
                }
            }
        });
    }

    public String getSelectedDateTime() {
        return selectedDateTime;
    }
}