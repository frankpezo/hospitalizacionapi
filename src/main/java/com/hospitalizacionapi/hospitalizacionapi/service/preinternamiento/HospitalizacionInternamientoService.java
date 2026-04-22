package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.HospitalizacionInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento.HospitalizacionInternamientoEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.HospitalizacionInternamientoRepository;

import jakarta.servlet.http.HttpSession;

@Service

public class HospitalizacionInternamientoService {
	private final HospitalizacionInternamientoRepository repository;

	@Autowired
	public HospitalizacionInternamientoService(HospitalizacionInternamientoRepository repository) {
		this.repository = repository;
	}

	public HospitalizacionInternamientoEntity guardar(HospitalizacionInternamientoDto dto, HttpSession session) {
		String idPersonalUser = (String) session.getAttribute("ID_PERSONAL");

		HospitalizacionInternamientoEntity entity;
		if (dto.getIdInt() != null && !dto.getIdInt().isBlank()) {
			entity = repository.findById(dto.getIdInt()).orElseGet(HospitalizacionInternamientoEntity::new);
			if (entity.getIdInt() == null || entity.getIdInt().isBlank()) {
				entity.setIdInt(dto.getIdInt());
			}
		} else {
			entity = new HospitalizacionInternamientoEntity();
			entity.setIdInt(String.valueOf(System.currentTimeMillis())); // Se generará el id_int por defecto
		}

		entity.setIdCtacte(dto.getIdCtacte());
		entity.setFecha(dto.getFecha());
		entity.setHora(dto.getHora());
		entity.setIdMedico(dto.getIdMedico());
		entity.setIdEspecialidad(dto.getIdEspecialidad());
		entity.setTipoInt(dto.getTipoInt());
		entity.setSucursal(dto.getSucursal());
		entity.setPaquete(dto.getPaquete());
		// Para formulario preinternamiento
		entity.setNroHab(dto.getNroHab());
		entity.setTipoHab(dto.getTipoHab());

		if (entity.getEstado() == null || entity.getEstado().isBlank()) {
			entity.setEstado("T"); // Nuevo registro
		}

		if (entity.getFechaPre() == null) {
			entity.setFechaPre(LocalDateTime.now());
		}

		if (entity.getUserPre() == null || entity.getUserPre().isBlank()) {
			entity.setUserPre(idPersonalUser);
		}

		entity.setIdPersonalUser(idPersonalUser);
		return repository.save(entity);
	}

	// Actualización parcial: solo actualiza campos no nulos
	public HospitalizacionInternamientoEntity actualizarParcial(HospitalizacionInternamientoDto dto) {
		if (dto.getIdInt() == null || dto.getIdInt().isBlank()) {
			throw new IllegalArgumentException("El idInt es obligatorio para actualizar");
		}
		HospitalizacionInternamientoEntity entity = repository.findById(dto.getIdInt())
				.orElseThrow(
						() -> new IllegalArgumentException("No existe internamiento con idInt: " + dto.getIdInt()));

		if (dto.getIdCtacte() != null)
			entity.setIdCtacte(dto.getIdCtacte());
		if (dto.getFecha() != null)
		    entity.setFecha(dto.getFecha());
		if (dto.getHora() != null)
		    entity.setHora(dto.getHora());
		if (dto.getIdMedico() != null)
			entity.setIdMedico(dto.getIdMedico());
		if (dto.getIdEspecialidad() != null)
			entity.setIdEspecialidad(dto.getIdEspecialidad());
		if (dto.getTipoInt() != null)
			entity.setTipoInt(dto.getTipoInt());
		if (dto.getSucursal() != null)
			entity.setSucursal(dto.getSucursal());
		if (dto.getPaquete() != null)
			entity.setPaquete(dto.getPaquete());
		if (dto.getNroHab() != null)
			entity.setNroHab(dto.getNroHab());
		if (dto.getTipoHab() != null)
			entity.setTipoHab(dto.getTipoHab());
		// Agrega más campos si es necesario

		return repository.save(entity);
	}

}
