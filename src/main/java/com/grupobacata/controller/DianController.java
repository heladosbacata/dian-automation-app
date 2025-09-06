package com.grupobacata.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dian")
@CrossOrigin(origins = "*") // permitir peticiones desde el frontend
public class DianController {

    @PostMapping("/download-invoices")
    public ResponseEntity<Map<String, Object>> downloadInvoices(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            String nit = request.get("nit");
            String tokenUrl = request.get("tokenUrl");
            String startDate = request.get("startDate");
            String endDate = request.get("endDate");

            // Simulación de la lógica de descarga
            // Aquí deberías llamar a SeleniumService para hacer la descarga real
            String result = "Facturas descargadas correctamente para NIT " + nit +
                    " desde " + startDate + " hasta " + endDate;

            response.put("success", true);
            response.put("message", result);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error en el backend: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
