package com.example.pdfdemo.service;

public interface PdfService {
    byte[] addPdf(String size, String text);

    byte[] addPdf2(String text, float x, float y, float size, float rotation);
}
