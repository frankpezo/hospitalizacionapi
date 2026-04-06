package com.hospitalizacionapi.hospitalizacionapi.controller.preinternamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpSession;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.HospitalizacionInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento.HospitalizacionInternamientoService;

@RestController
@RequestMapping("/api")
public class HospitalizacionInternamientoController {

	@Autowired
	private HospitalizacionInternamientoService service;

	@PostMapping("/registerhopsint")
	public ResponseEntity<Map<String, Object>> registarHospiInternamiento(
			@RequestBody HospitalizacionInternamientoDto dto,
			HttpSession session) {
		Map<String, Object> response = new HashMap<>();
		try {
			service.guardar(dto, session);
			response.put("estado", "success");
			response.put("mensaje", "Se registó primer formulario");
			return ResponseEntity.ok(response);
		} catch (Exception e) {
			response.put("estado", "error");
			response.put("mensaje", "Error al registrar" + e.getMessage());
			return ResponseEntity.status(500).body(response);
		}
	}
}
