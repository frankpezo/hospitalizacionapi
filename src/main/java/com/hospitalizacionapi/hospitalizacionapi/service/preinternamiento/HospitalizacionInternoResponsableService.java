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
		if (dto == null || dto.getIdInt() == null || dto.getIdInt().isBlank()) {
			throw new IllegalArgumentException("Debe enviar idInt para responsable");
		}

		HospitalizacionInternoResponsable entity = repository.findFirstByIdInt(dto.getIdInt())
				.orElseGet(HospitalizacionInternoResponsable::new);

		if (entity.getIdResp() == null || entity.getIdResp().isBlank()) {
			entity.setIdResp(generarIdUnico()); // Nuevo
		}

		entity.setIdInt(dto.getIdInt());
		entity.setNombre(dto.getNombre());
		entity.setDirec(dto.getDirec());
		entity.setFono(dto.getFono());
		return repository.save(entity);
	}

	// Actualización parcial: solo actualiza campos no nulos
	public HospitalizacionInternoResponsable actualizarParcial(HospitalizacionInternoResponsableDto dto) {
		if (dto == null || dto.getIdInt() == null || dto.getIdInt().isBlank()) {
			throw new IllegalArgumentException("Debe enviar idInt para responsable");
		}
		HospitalizacionInternoResponsable entity = repository.findFirstByIdInt(dto.getIdInt())
				.orElseThrow(() -> new IllegalArgumentException("No existe responsable para idInt: " + dto.getIdInt()));

		if (dto.getNombre() != null)
			entity.setNombre(dto.getNombre());
		if (dto.getDirec() != null)
			entity.setDirec(dto.getDirec());
		if (dto.getFono() != null)
			entity.setFono(dto.getFono());
		// Agrega más campos si es necesario

		return repository.save(entity);
	}

	// Método privado para generar el ID único tipo 'crea_id()'
	private String generarIdUnico() {
		return java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
				.format(java.time.LocalDateTime.now());
	}
}
