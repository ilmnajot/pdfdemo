package com.example.pdfdemo.controller;

import com.example.pdfdemo.dto.PdfDto;
import com.example.pdfdemo.service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/pdfs")
public class PdfController {

    private final PdfService service;

    @GetMapping("/api/pdf-size")
    public ResponseEntity<byte[]> getPdf(
            @RequestParam(defaultValue = "A4") String size,
            @RequestParam(defaultValue = "exmaple") String text
    ) {
        byte[] bytes = this.service.addPdf(size, text);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment, filename=" + size.toLowerCase() + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(bytes);
    }

    @GetMapping("/api/pdf")
    public ResponseEntity<byte[]> getPdf(
            @RequestParam String text,
            @RequestParam float x,
            @RequestParam float y,
            @RequestParam(defaultValue = "12") float size,
            @RequestParam(defaultValue = "0") float rotation
    ) {
        byte[] bytes = this.service.addPdf2(text, x, y, size, rotation);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(bytes);
    }

    @GetMapping("/v3/api/pdf")
    public ResponseEntity<byte[]> pdfv3(@RequestBody PdfDto dto) {
        byte[] bytes = this.service.pdfv3(dto);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(bytes);
    }
}
