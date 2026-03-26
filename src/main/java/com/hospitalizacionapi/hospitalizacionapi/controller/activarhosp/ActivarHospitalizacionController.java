package com.hospitalizacionapi.hospitalizacionapi.controller.activarhosp;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.config.security.RequireAccess;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.BusquedaPacienteRequest;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.CuentaInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.PacienteBusquedaDto;
import com.hospitalizacionapi.hospitalizacionapi.service.activarhosp.ActivarHospitalizacionService;

@RestController
@RequestMapping("api")
public class ActivarHospitalizacionController {
	private final ActivarHospitalizacionService service;

	public ActivarHospitalizacionController(ActivarHospitalizacionService service) {
		this.service = service;
	}

	@PostMapping("/buscarpaciente")
	@RequireAccess(391)
	public ResponseEntity<Map<String, Object>> buscar(@RequestBody BusquedaPacienteRequest request) {
		// Si el modo es CUENTA, devolver detalles completos
		if (request != null && "CUENTA".equalsIgnoreCase(request.getModo())) {
			List<com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.CuentaDetalleDto> data = service
					.buscarPorCuentaDetalle(request.getNroCuenta());
			return ResponseEntity.ok(Map.of(
					"success", true,
					"data", data,
					"total", data.size()));
		} else {
			List<PacienteBusquedaDto> data = service.buscarPacientes(request);
			return ResponseEntity.ok(Map.of(
					"success", true,
					"data", data,
					"total", data.size()));
		}
	}

	@GetMapping("/pacientes/{idPersonal}/cuentas")
	@RequireAccess(391)
	public ResponseEntity<Map<String, Object>> listarCuentas(@PathVariable String idPersonal) {
		List<CuentaInternamientoDto> data = service.listarCuentasInternamiento(idPersonal);
		return ResponseEntity.ok(Map.of(
				"success", true,
				"data", data,
				"total", data.size()));
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleBadRequest(IllegalArgumentException ex) {
		return ResponseEntity.badRequest().body(Map.of(
				"success", false,
				"message", ex.getMessage()));
	}

}
