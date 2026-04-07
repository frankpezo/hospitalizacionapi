package com.hospitalizacionapi.hospitalizacionapi.controller.ciediagnostico;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.ciediagnostico.CieDiagnosticoDto;
import com.hospitalizacionapi.hospitalizacionapi.service.ciediagnostico.CieDiagnosticoService;

@RestController
@RequestMapping("/api")
public class CieDiagnosticoController {

	@Autowired
	private CieDiagnosticoService service; 


	@GetMapping("/ciediagnostico")
	public Map<String, Object> listar(){
		List<CieDiagnosticoDto> data = service.listaCieDiagnosticoService();
		Map<String, Object> response = new HashMap<>();
		response.put("estado", "success");
		response.put("data", data);
		
		return response;
	}
}
