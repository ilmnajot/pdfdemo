package com.example.pdfdemo.service;

import com.example.pdfdemo.dto.PdfDto;

public interface PdfService {
    byte[] addPdf(String size, String text);

    byte[] addPdf2(String text, float x, float y, float size, float rotation);

    byte[] pdfv3(PdfDto dto);
}
