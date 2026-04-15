package com.hospitalizacionapi.hospitalizacionapi.controller.internamiento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.HospitalizacionInternamientoRepository;

@RestController
@RequestMapping("/api")
public class InternamientoCuentaController {
	
	@Autowired
	private HospitalizacionInternamientoRepository repository; 
	
	
	 @GetMapping("/cuentaporinternamiento/{idInt}")
	public String obtenerIdCtactePorInt(@PathVariable String idInt) {
		return repository.findIdCtacteByIdInt(idInt);
	}
}
