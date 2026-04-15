package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.response.ResponsableInternamientoResponse;
import com.hospitalizacionapi.hospitalizacionapi.service.internamiento.HospIntRespService;

@RestController
@RequestMapping("/api")
public class HospIntRespController {

	@Autowired
	private HospIntRespService service;

	@GetMapping("/hosprespint/{idInt}")
	public java.util.Map<String, Object> getResponsablePorInt(@PathVariable String idInt) {
		ResponsableInternamientoResponse responsable = service.getResponsableVByIdInt(idInt);
		java.util.Map<String, Object> response = new java.util.HashMap<>();
		response.put("estado", "success");
		response.put("responsable", responsable);
		return response;
	}
}
