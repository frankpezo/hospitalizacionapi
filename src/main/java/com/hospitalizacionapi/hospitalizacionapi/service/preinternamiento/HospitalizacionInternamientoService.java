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
		HospitalizacionInternamientoEntity entity = new HospitalizacionInternamientoEntity();
		String idPersonalUser = (String) session.getAttribute("ID_PERSONAL");
		entity.setIdInt(String.valueOf(System.currentTimeMillis())); // Se generará el id_int por defecto
		entity.setIdCtacte(dto.getIdCtacte());
		entity.setIdMedico(dto.getIdMedico());
		entity.setIdEspecialidad(dto.getIdEspecialidad());
		entity.setTipoInt(dto.getTipoInt());
		entity.setEstado("T"); // Por defecto es valor true
		entity.setIdPersonalUser(idPersonalUser);
		entity.setSucursal(dto.getSucursal());
		entity.setPaquete(dto.getPaquete());
		entity.setFechaPre(LocalDateTime.now());
		entity.setUserPre(idPersonalUser);
		return repository.save(entity);
	}

}
