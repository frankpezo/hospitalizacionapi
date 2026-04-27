package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.ModoCuentaDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda.ModoCuentaRepository;

@Service
public class ModoCuentaService {
	
	@Autowired
	private ModoCuentaRepository repository;
	
	public List<ModoCuentaDto> buscarInternamientoModoCuenta(String nroCuenta){
			List<Object[]> resultados = repository.buscarInternamientoModoCuenta((nroCuenta == null || nroCuenta.isBlank()) ? null : nroCuenta);
			
			return resultados.stream().map(obj->new ModoCuentaDto(
							obj[0] != null ? obj[0].toString() : null,
							obj[1] != null ? obj[1].toString() : null,
						    obj[2] != null ? obj[2].toString() : null
					)).toList();
	}
	
}
