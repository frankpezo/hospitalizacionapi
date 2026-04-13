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
		entity.setIdMedico(dto.getIdMedico());
		entity.setIdEspecialidad(dto.getIdEspecialidad());
		entity.setTipoInt(dto.getTipoInt());
		entity.setSucursal(dto.getSucursal());
		entity.setPaquete(dto.getPaquete());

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

}
