package com.example.document_service.util;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

@Component
public class PdfExporterUtil {

    public byte[] exportText(String title, String content) {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            PdfWriter.getInstance(document, outputStream);
            document.open();

            if (title != null && !title.isBlank()) {
                Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
                document.add(new Paragraph(title, titleFont));
                document.add(new Paragraph(" "));
            }

            String safeContent = content == null ? "" : content;
            for (String line : safeContent.split("\\R", -1)) {
                document.add(new Paragraph(line));
            }

            document.close();
            return outputStream.toByteArray();
        } catch (DocumentException e) {
            throw new IllegalStateException("Cannot generate PDF", e);
        }
    }
}