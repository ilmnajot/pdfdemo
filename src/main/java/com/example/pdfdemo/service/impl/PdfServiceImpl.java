package com.example.pdfdemo.service.impl;

import com.example.pdfdemo.dto.PdfDto;
import com.example.pdfdemo.service.PdfService;
import com.lowagie.text.*;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Slf4j
@Service
@RequiredArgsConstructor
public class PdfServiceImpl implements PdfService {


    @Override
    public byte[] addPdf(String size, String text) {
        return createPdfWithSize(size, text);
    }

    @Override
    public byte[] addPdf2(String text, float x, float y, float size, float rotation) {
        return this._addPdf(text, x, y, size, rotation);
    }

    @Override
    public byte[] pdfv3(PdfDto dto) {
        return _pdfv3(dto);
    }

    private byte[] _pdfv3(PdfDto dto) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(_getPageSize(dto.pageSize()));

        try {
            PdfWriter writer = PdfWriter.getInstance(document, out);
            document.open();
            PdfContentByte directContent = writer.getDirectContent();
            for (PdfDto.PdfRecord e : dto.list()) {
                Font font = new Font(Font.HELVETICA, e.size(), Font.NORMAL);
                ColumnText.showTextAligned(
                        directContent,
                        Element.ALIGN_LEFT,
                        new Phrase(e.text(), font),
                        e.x(),
                        e.y(),
                        e.rotation()
                );

            }
        } catch (DocumentException de) {
            log.info(de.getMessage());
            if (document.isOpen()) {
                document.close();
            }
        } finally {
            document.close();
        }

        return out.toByteArray();
    }

    private Rectangle _getPageSize(String in) {
        return switch (in) {
            case "A5" -> PageSize.A5;
            case "LETTER" -> PageSize.LETTER;
            default -> PageSize.A4;
        };
    }

    private byte[] _addPdf(String text, float x, float y, float size, float rotation) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        try {
            PdfWriter writer = PdfWriter.getInstance(document, out);
            document.open();
            Font font = new Font(2, size, Font.BOLD);
            ColumnText.showTextAligned(
                    writer.getDirectContent(),
                    Element.ALIGN_LEFT,
                    new Phrase(text, font),
                    x,
                    y,
                    rotation
            );
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } finally {
            document.close();
        }

        return out.toByteArray();
    }

    public byte[] createPdfWithSize(String size, String text) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        // 1. Sahifa o'lchamini tan lash
        Rectangle pageSize = switch (size.toUpperCase()) {
            case "A5" -> PageSize.A5;
            case "LETTER" -> PageSize.LETTER;
            case "A4_LANDSCAPE" -> PageSize.A4.rotate(); // A4 yotgan holatda
            case "CUSTOM" -> new Rectangle((int) 300f, (int) 500f); // Kenglik x Balandlik (pointlarda)
            default -> PageSize.A4;
        };

        // 2. Tanlangan o'lcham bilan Document yaratish
        Document document = new Document(pageSize);

        try {
            PdfWriter.getInstance(document, out);
            document.open();
            document.add(new Paragraph("Sahifa o'lchami: " + size));
            document.add(new Paragraph(text));
        } finally {
            document.close();
        }

        return out.toByteArray();
    }
}
