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
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;

public class PdfUtil {

    public static void exportOrderToPdf(Order order) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("ذخیره فاکتور PDF");
        fileChooser.setSelectedFile(new File("Invoice_" + order.getId() + ".pdf"));

        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            Document document = new Document();

            try {
                PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
                writer.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
                document.open();

                BaseFont bFont = BaseFont.createFont("c:/windows/fonts/tahoma.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                Font font = new Font(bFont, 12, Font.NORMAL);
                Font titleFont = new Font(bFont, 18, Font.BOLD);

                Paragraph title = new Paragraph("فاکتور فروشگاه", titleFont);
                title.setAlignment(Element.ALIGN_CENTER);
                document.add(title);
                document.add(new Paragraph(" "));

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm");
                document.add(new Paragraph("شماره سفارش: " + order.getId(), font));
                document.add(new Paragraph("تاریخ: " + sdf.format(order.getOrderDate()), font));
                document.add(new Paragraph(" "));

                PdfPTable table = new PdfPTable(4);
                table.setWidthPercentage(100);
                table.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);

                String[] headers = {"نام محصول", "تعداد", "قیمت واحد", "قیمت کل"};
                for (String header : headers) {
                    PdfPCell cell = new PdfPCell(new Phrase(header, font));
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                    table.addCell(cell);
                }

                if (order.getItems() != null) {
                    for (OrderItem item : order.getItems()) {
                        table.addCell(new Phrase(item.getProductName(), font));
                        table.addCell(new Phrase(String.valueOf(item.getQuantity()), font));
                        table.addCell(new Phrase(String.valueOf(item.getUnitPrice()), font));
                        table.addCell(new Phrase(String.valueOf(item.getTotalPrice()), font));
                    }
                }

                document.add(table);
                document.add(new Paragraph(" "));

                Paragraph total = new Paragraph("مبلغ کل فاکتور: " + order.getTotalAmount() + " تومان", titleFont);
                total.setAlignment(Element.ALIGN_LEFT);
                document.add(total);

                document.close();
                JOptionPane.showMessageDialog(null, "فاکتور با موفقیت ذخیره شد!", "موفقیت", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "خطا در تولید فایل PDF!", "خطا", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
