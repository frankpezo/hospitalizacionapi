package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento.busqueda;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.ModoCuentaDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda.ModoCuentaService;


@RestController
@RequestMapping("/api")
public class ModoCuentaController {
	@Autowired
	private ModoCuentaService service;
	
	
	@PostMapping("/buscarintmodocuenta")
	public  ResponseEntity<Map<String, Object>> buscarModoCuentaApi(@RequestBody(required = false) Map<String, String> body){
		
		 String nroCuenta = body != null ? body.get("nroCuenta") : null;
		
		List<ModoCuentaDto> data = service.buscarInternamientoModoCuenta(nroCuenta);
		
		Map<String, Object> response = new HashMap<>();
		
		if(data == null || data.isEmpty()) {
			response.put("estado", "message");
            response.put("mensaje","Cuenta sin internamiento registrado o no es una cuenta hospitalaria");
            
            return ResponseEntity.ok(response);
		}
		
		response.put("estado", "success");
        response.put("data", data);

        return ResponseEntity.ok(response);
		
	}
}
