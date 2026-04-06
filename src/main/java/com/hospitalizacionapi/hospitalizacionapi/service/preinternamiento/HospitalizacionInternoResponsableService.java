package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.HospitalizacionInternoResponsableDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternoResponsable.HospitalizacionInternoResponsable;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.HospitalizacionInternoResponsableRepository;

@Service
public class HospitalizacionInternoResponsableService {
	private final HospitalizacionInternoResponsableRepository repository;

	public HospitalizacionInternoResponsableService(HospitalizacionInternoResponsableRepository repository) {
		this.repository = repository;
	}

	public HospitalizacionInternoResponsable guardar(HospitalizacionInternoResponsableDto dto) {
		HospitalizacionInternoResponsable entity = new HospitalizacionInternoResponsable();
		entity.setIdResp(generarIdUnico()); // Genera el ID aquí
		entity.setIdInt(dto.getIdInt());
		entity.setNombre(dto.getNombre());
		entity.setDirec(dto.getDirec());
		entity.setFono(dto.getFono());
		return repository.save(entity);
	}

	// Método privado para generar el ID único tipo 'crea_id()'
	private String generarIdUnico() {
		return java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
				.format(java.time.LocalDateTime.now());
	}
}
