package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.RegistroPreinternamientoRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento.RegistroPreinternamientoService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class RegistroPreinternamientoController {

	
    private final RegistroPreinternamientoService registroPreinternamientoService;

    public RegistroPreinternamientoController(RegistroPreinternamientoService registroPreinternamientoService) {
        this.registroPreinternamientoService = registroPreinternamientoService;
    }

    @PostMapping("/registerhopsintcompleto")
    public ResponseEntity<Map<String, Object>> registrarCompleto(
            @RequestBody RegistroPreinternamientoRequestDto request,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        try {
            String idInt = registroPreinternamientoService.registrarCompleto(request, session);
            response.put("estado", "success");
            response.put("mensaje", "Se registró internamiento y responsable");
            response.put("idInt", idInt);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("estado", "error");
            response.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("estado", "error");
            response.put("mensaje", "Error al registrar: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}