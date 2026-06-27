package com.nutriflow.nutriflow_backend.controller;

import com.nutriflow.nutriflow_backend.service.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/gemini")
@CrossOrigin(origins = "http://localhost:3000")
public class GeminiController {

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/analizar")
    public ResponseEntity<String> analizarImagen(
            @RequestParam("imagen") MultipartFile imagen) {
        try {
            String resultado = geminiService.analizarImagen(imagen);
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}