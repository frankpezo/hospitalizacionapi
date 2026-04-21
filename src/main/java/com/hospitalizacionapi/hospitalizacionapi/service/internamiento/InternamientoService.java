package com.hospitalizacionapi.hospitalizacionapi.service.internamiento;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.DetalleInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.InternamientoRepository;

@Service
public class InternamientoService {
	private final InternamientoRepository repository; 
	
	public InternamientoService(InternamientoRepository repository) {
		this.repository = repository;
	}
	
	public DetalleInternamientoDto obtenerDetalleInternamiento(String idInt) {
			return repository.obtenerDetalleInternamiento(idInt);
	}
}
