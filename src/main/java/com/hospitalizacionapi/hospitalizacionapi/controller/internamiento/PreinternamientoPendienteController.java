package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.PreinternamientoPendienteDto;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.PreinternaminetoPendienteService;

@RestController
@RequestMapping("/api/internamiento")
public class PreinternamientoPendienteController {

	@Autowired
	private PreinternaminetoPendienteService service; 
	
	   @GetMapping("/preintpendientes")
	    public Map<String, Object> listarPendientes() {
	        List<PreinternamientoPendienteDto> data = service.listarPendientes();

	        Map<String, Object> response = new HashMap<>();
	        response.put("estado", "success");
	        response.put("data", data);
	        return response;
	    }
}
