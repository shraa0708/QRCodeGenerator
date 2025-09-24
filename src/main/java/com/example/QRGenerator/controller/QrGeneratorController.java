package com.example.QRGenerator.controller;

import com.example.QRGenerator.service.QrGeneratorService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
@Controller
public class QrGeneratorController {
    @Autowired
    private QrGeneratorService qrCodeService;

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @PostMapping("/generate")
    @ResponseBody
    public ResponseEntity<byte[]> generateQrCode(
            @RequestParam("text") String text,
            @RequestParam(value = "width", defaultValue = "300") int width,
            @RequestParam(value = "height", defaultValue = "300") int height) {

        try {
            byte[] qrCodeBytes = qrCodeService.generateQrCode(text, width, height);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);
            headers.setContentDispositionFormData("attachment", "qrcode.png");

            return new ResponseEntity<>(qrCodeBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/generate-base64")
    @ResponseBody
    public ResponseEntity<Map<String, String>> generateQrCodeBase64(
            @RequestParam("text") String text,
            @RequestParam(value = "width", defaultValue = "300") int width,
            @RequestParam(value = "height", defaultValue = "300") int height) {

        try {
            byte[] qrCodeBytes = qrCodeService.generateQrCode(text, width, height);
            String base64Image = java.util.Base64.getEncoder().encodeToString(qrCodeBytes);

            Map<String, String> response = new HashMap<>();
            response.put("image", "data:image/png;base64," + base64Image);
            response.put("success", "true");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Failed to generate QR code: " + e.getMessage());
            response.put("success", "false");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/read")
    @ResponseBody
    public ResponseEntity<Map<String, String>> readQrCode(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                Map<String, String> response = new HashMap<>();
                response.put("error", "Please select a file");
                response.put("success", "false");
                return ResponseEntity.badRequest().body(response);
            }

            String qrText = qrCodeService.readQrCode(file);

            Map<String, String> response = new HashMap<>();
            response.put("text", qrText);
            response.put("success", "true");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Failed to read QR code: " + e.getMessage());
            response.put("success", "false");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/api/generate")
    @ResponseBody
    public ResponseEntity<byte[]> generateQrCodeApi(
            @RequestParam("text") String text,
            @RequestParam(value = "width", defaultValue = "300") int width,
            @RequestParam(value = "height", defaultValue = "300") int height) {

        try {
            byte[] qrCodeBytes = qrCodeService.generateQrCode(text, width, height);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);

            return new ResponseEntity<>(qrCodeBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
