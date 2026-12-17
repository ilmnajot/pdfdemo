package com.example.pdfdemo.dto;

import java.util.List;

public record PdfDto(
        List<PdfRecord> list,
        String pageSize
) {
    public record PdfRecord(
            String text,
            float x,
            float y,
            float size,
            float rotation
    ) {
    }
}
