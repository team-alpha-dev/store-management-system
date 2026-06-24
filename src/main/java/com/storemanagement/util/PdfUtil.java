package com.storemanagement.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PdfUtil {

    private static final Logger LOGGER = Logger.getLogger(PdfUtil.class.getName());

    // متد اول: خروجی فاکتور مشتری (تب سوابق خرید)
    public static void exportOrderToPdf(Order order) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("ذخیره فاکتور PDF");
        fileChooser.setSelectedFile(new File("Invoice_" + order.getId() + ".pdf"));

        if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            Document document = new Document(PageSize.A4, 36, 36, 45, 45);

            try {
                PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
                writer.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
                document.open();

                BaseColor primaryColor = new BaseColor(44, 62, 80);
                BaseColor rowAltColor = new BaseColor(245, 247, 250);
                BaseColor borderColor = new BaseColor(215, 219, 221);

                BaseFont bFont = BaseFont.createFont("c:/windows/fonts/tahoma.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                Font font = new Font(bFont, 11, Font.NORMAL);
                Font boldFont = new Font(bFont, 11, Font.BOLD);
                Font titleFont = new Font(bFont, 20, Font.BOLD, primaryColor);
                Font headerFont = new Font(bFont, 11, Font.BOLD, BaseColor.WHITE);

                PdfPTable titleTable = new PdfPTable(1);
                titleTable.setWidthPercentage(100);
                titleTable.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
                titleTable.setSpacingAfter(20f);

                PdfPCell titleCell = new PdfPCell(new Phrase("فاکتور رسمی فروش کالا", titleFont));
                titleCell.setBorder(Rectangle.NO_BORDER);
                titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                titleTable.addCell(titleCell);
                document.add(titleTable);

                PdfPTable infoTable = new PdfPTable(2);
                infoTable.setWidthPercentage(100);
                infoTable.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
                infoTable.setSpacingAfter(15f);

                PdfPCell cellId = new PdfPCell(new Phrase("شماره فاکتور: " + order.getId(), font));
                cellId.setBorder(Rectangle.NO_BORDER);
                cellId.setHorizontalAlignment(Element.ALIGN_RIGHT);
                infoTable.addCell(cellId);

                String dateString = (order.getOrderDate() != null) ? String.valueOf(order.getOrderDate()) : "---";
                PdfPCell cellDate = new PdfPCell(new Phrase("تاریخ ثبت: " + dateString, font));
                cellDate.setBorder(Rectangle.NO_BORDER);
                cellDate.setHorizontalAlignment(Element.ALIGN_LEFT);
                infoTable.addCell(cellDate);
                document.add(infoTable);

                PdfPTable table = new PdfPTable(4);
                table.setWidthPercentage(100);
                table.setWidths(new float[]{45f, 15f, 20f, 20f});
                table.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);

                String[] headers = {"نام محصول / کالا", "تعداد", "قیمت واحد (تومان)", "قیمت کل (تومان)"};
                for (String header : headers) {
                    PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setBackgroundColor(primaryColor);
                    cell.setBorderColor(primaryColor);
                    cell.setPadding(8f);
                    table.addCell(cell);
                }

                int rowIndex = 0;
                if (order.getItems() != null) {
                    for (OrderItem item : order.getItems()) {
                        BaseColor currentBg = (rowIndex % 2 == 1) ? rowAltColor : BaseColor.WHITE;

                        PdfPCell nameCell = new PdfPCell(new Phrase(item.getProductName(), font));
                        nameCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        nameCell.setBackgroundColor(currentBg);
                        nameCell.setBorderColor(borderColor);
                        nameCell.setPadding(7f);
                        table.addCell(nameCell);

                        PdfPCell qtyCell = new PdfPCell(new Phrase(String.valueOf(item.getQuantity()), font));
                        qtyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        qtyCell.setBackgroundColor(currentBg);
                        qtyCell.setBorderColor(borderColor);
                        qtyCell.setPadding(7f);
                        table.addCell(qtyCell);

                        PdfPCell unitCell = new PdfPCell(new Phrase(String.format("%,d", (long) item.getUnitPrice()), font));
                        unitCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        unitCell.setBackgroundColor(currentBg);
                        unitCell.setBorderColor(borderColor);
                        unitCell.setPadding(7f);
                        table.addCell(unitCell);

                        PdfPCell totalCell = new PdfPCell(new Phrase(String.format("%,d", (long) item.getTotalPrice()), font));
                        totalCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        totalCell.setBackgroundColor(currentBg);
                        totalCell.setBorderColor(borderColor);
                        totalCell.setPadding(7f);
                        table.addCell(totalCell);

                        rowIndex++;
                    }
                }

                PdfPCell totalLabelCell = new PdfPCell(new Phrase("جمع کل فاکتور بر حسب تومان:", boldFont));
                totalLabelCell.setColspan(3);
                totalLabelCell.setHorizontalAlignment(Element.ALIGN_LEFT);
                totalLabelCell.setBackgroundColor(rowAltColor);
                totalLabelCell.setBorderColor(borderColor);
                totalLabelCell.setPadding(9f);
                table.addCell(totalLabelCell);

                PdfPCell totalValCell = new PdfPCell(new Phrase(String.format("%,d", order.getTotalAmount()), boldFont));
                totalValCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                totalValCell.setBackgroundColor(rowAltColor);
                totalValCell.setBorderColor(borderColor);
                totalValCell.setPadding(9f);
                table.addCell(totalValCell);

                document.add(table);
                document.close();
                JOptionPane.showMessageDialog(null, "فاکتور با موفقیت ذخیره شد!", "موفقیت", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "خطا در تولید فایل فاکتور PDF", e);
                JOptionPane.showMessageDialog(null, "خطا در تولید فایل PDF!", "خطا", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void exportTableToPdf(String title, DefaultTableModel model) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("ذخیره گزارش PDF");
        fileChooser.setSelectedFile(new File(title + ".pdf"));

        if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            Document document = new Document(PageSize.A4, 36, 36, 45, 45);

            try {
                PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
                writer.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
                document.open();

                BaseColor primaryColor = new BaseColor(52, 152, 219);
                BaseColor rowAltColor = new BaseColor(248, 249, 250);
                BaseColor borderColor = new BaseColor(230, 233, 235);

                BaseFont bFont = BaseFont.createFont("c:/windows/fonts/tahoma.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                Font font = new Font(bFont, 11, Font.NORMAL);
                Font titleFont = new Font(bFont, 16, Font.BOLD, primaryColor);
                Font headerFont = new Font(bFont, 11, Font.BOLD, BaseColor.WHITE);

                PdfPTable titleTable = new PdfPTable(1);
                titleTable.setWidthPercentage(100);
                titleTable.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
                titleTable.setSpacingAfter(15f);

                PdfPCell titleCell = new PdfPCell(new Phrase(title, titleFont));
                titleCell.setBorder(Rectangle.NO_BORDER);
                titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                titleTable.addCell(titleCell);
                document.add(titleTable);

                PdfPTable table = new PdfPTable(model.getColumnCount());
                table.setWidthPercentage(100);
                table.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);

                for (int col = 0; col < model.getColumnCount(); col++) {
                    PdfPCell cell = new PdfPCell(new Phrase(model.getColumnName(col), headerFont));
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setBackgroundColor(primaryColor);
                    cell.setBorderColor(primaryColor);
                    cell.setPadding(8f);
                    table.addCell(cell);
                }

                for (int row = 0; row < model.getRowCount(); row++) {
                    BaseColor currentBg = (row % 2 == 1) ? rowAltColor : BaseColor.WHITE;
                    for (int col = 0; col < model.getColumnCount(); col++) {
                        String value = String.valueOf(model.getValueAt(row, col));
                        PdfPCell cell = new PdfPCell(new Phrase(value, font));
                        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        cell.setBackgroundColor(currentBg);
                        cell.setBorderColor(borderColor);
                        cell.setPadding(6f);
                        table.addCell(cell);
                    }
                }

                document.add(table);
                document.close();
                JOptionPane.showMessageDialog(null, "گزارش PDF با موفقیت ذخیره شد!", "موفقیت", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "خطا در تولید فایل گزارش PDF", e);
                JOptionPane.showMessageDialog(null, "خطا در تولید فایل گزارش PDF!", "خطا", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}