package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento.busqueda;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.DetalleCuentaCtacteDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda.DetalleCuentaCtacteService;

@RestController
@RequestMapping("/api")
public class DetalleCuentaCtacteController {
	
	@Autowired
	private DetalleCuentaCtacteService service; 
	
	
	@GetMapping("/cuentadetallectacte/{idCtacte}")
	public ResponseEntity<Map<String, Object>> buscarDetalleCuentaCtacteByIdApi(
	        @PathVariable String idCtacte) {

	    List<DetalleCuentaCtacteDto> data = service.ShowDetalleCuentaCtacteById(idCtacte);

	    Map<String, Object> response = new HashMap<>();
	    response.put("estado", "success");
	    response.put("data", data);

	    return ResponseEntity.ok(response);
	}
	 
	 /*@PostMapping("/cuentadetallectacte")
		public ResponseEntity<Map<String, Object>> buscarDetalleCuentaCtacteByIdApi(@RequestBody(required = false) Map<String, String> body){
			String idCtacte = body != null ? body.get("idCtacte") : null;
			
			List<DetalleCuentaCtacteDto> data = service.ShowDetalleCuentaCtacteById(idCtacte);
			
			Map<String, Object> response = new HashMap<>();
			
				response.put("estado", "success");
				response.put("data", data);
				
			return ResponseEntity.ok(response);
		}*/
}
