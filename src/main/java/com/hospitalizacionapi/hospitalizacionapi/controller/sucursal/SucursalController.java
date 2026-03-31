package com.hospitalizacionapi.hospitalizacionapi.controller.sucursal;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.sucursal.SucursalDto;
import com.hospitalizacionapi.hospitalizacionapi.service.sucursal.SucursalService;

@RestController
@RequestMapping("/api")
public class SucursalController {
	@Autowired
	private SucursalService service; 
	
	@GetMapping("/sucursal")
	 public Map<String, Object> listar(){
		List<SucursalDto> data = service.listarSucursal();
		Map<String, Object> response = new HashMap<>();
		response.put("estado", "success");
		response.put("data", data);
		return response;
	}
	
	
}
