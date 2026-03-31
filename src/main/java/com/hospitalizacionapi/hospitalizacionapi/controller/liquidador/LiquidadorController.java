package com.hospitalizacionapi.hospitalizacionapi.controller.liquidador;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.liquidador.LiquidadorDto;
import com.hospitalizacionapi.hospitalizacionapi.service.liquidador.LiquidadorService;

@RestController
@RequestMapping("/api")
public class LiquidadorController {
	
	@Autowired
	private LiquidadorService service; 
	
	@GetMapping("/liquidador")
	public Map<String, Object> listar(){
		List<LiquidadorDto> data = service.listaLiquidadorService();
		Map<String, Object> response = new HashMap<>();
		
		response.put("estado", "success");
		response.put("data", data);
		
		return response;
	}

}
