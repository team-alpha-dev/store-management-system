package com.storemanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportView extends JPanel {

    public interface ReportViewListener {
        void onGenerateReport();
    }

    private JTable customerSummaryTable;
    private JTable topProductsTable;
    private DefaultTableModel customerSummaryModel;
    private DefaultTableModel topProductsModel;
    private JLabel totalRevenueLabel;
    private JLabel totalOrdersLabel;
    private JLabel avgOrderValueLabel;
    private JButton generateButton;
    private ReportViewListener listener;

    public ReportView() {
        initUI();
    }

    public void setListener(ReportViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.RIGHT);
        tabbedPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        customerSummaryModel = new DefaultTableModel(new Object[]{"مشتری", "تعداد سفارش", "مبلغ کل"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        customerSummaryTable = new JTable(customerSummaryModel);
        customerSummaryTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane customerScroll = new JScrollPane(customerSummaryTable);
        tabbedPane.addTab("خلاصه مشتریان", customerScroll);

        topProductsModel = new DefaultTableModel(new Object[]{"کالا", "تعداد فروش"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        topProductsTable = new JTable(topProductsModel);
        topProductsTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane productScroll = new JScrollPane(topProductsTable);
        tabbedPane.addTab("کالاهای پرفروش", productScroll);

        add(tabbedPane, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        totalRevenueLabel = new JLabel("درآمد کل: ۰ ریال");
        totalOrdersLabel = new JLabel("تعداد سفارش: ۰");
        avgOrderValueLabel = new JLabel("میانگین ارزش سفارش: ۰ ریال");
        summaryPanel.add(totalRevenueLabel);
        summaryPanel.add(totalOrdersLabel);
        summaryPanel.add(avgOrderValueLabel);
        add(summaryPanel, BorderLayout.NORTH);

        generateButton = new JButton("تولید گزارش");
        add(generateButton, BorderLayout.SOUTH);

        generateButton.addActionListener(e -> {
            if (listener != null) {
                listener.onGenerateReport();
            }
        });
    }

    public void updateCustomerSummary(List<Object[]> data) {
        customerSummaryModel.setRowCount(0);
        for (Object[] row : data) {
            customerSummaryModel.addRow(row);
        }
    }

    public void updateTopProducts(List<Object[]> data) {
        topProductsModel.setRowCount(0);
        for (Object[] row : data) {
            topProductsModel.addRow(row);
        }
    }

    public void setSummaryStats(long totalRevenue, int totalOrders, long averageValue) {
        totalRevenueLabel.setText(String.format("درآمد کل: %,d ریال", totalRevenue));
        totalOrdersLabel.setText("تعداد سفارش: " + totalOrders);
        avgOrderValueLabel.setText(String.format("میانگین ارزش سفارش: %,d ریال", averageValue));
    }
}
