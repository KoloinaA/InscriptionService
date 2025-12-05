package com.example.Inscription.controller;

import com.example.Inscription.model.BordereauData;
import com.example.Inscription.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/pdf")
@CrossOrigin("*")
public class PdfController {
    @Autowired
    private PdfService pdfService;

    @GetMapping("/extract")
    public BordereauData extraireBordereau() throws Exception {
        return pdfService.extraireBordereau();
    }

    @GetMapping("/verificationAutomatique")
    public void verificationAuto() throws Exception {
        pdfService.verifierTousLesBordereaux();
    }
}
