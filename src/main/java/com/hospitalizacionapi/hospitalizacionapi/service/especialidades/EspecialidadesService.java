package com.hospitalizacionapi.hospitalizacionapi.service.especialidades;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.especialidades.EspecialidadesDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.especialidades.EspecialidadesEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.especialidades.EspecialidadesRepository;

@Service
public class EspecialidadesService {
	@Autowired
	private EspecialidadesRepository repository;
	
	public List<EspecialidadesDto> listaEspecialidadesService(){
			List<EspecialidadesEntity> lista = repository.listarEspecialidades();
			List<EspecialidadesDto> respuesta = new ArrayList<>();
			
			for(EspecialidadesEntity datos : lista) {
				EspecialidadesDto dto = new EspecialidadesDto();
					dto.setIdEspecialidad(datos.getIdEspecialidad());
					dto.setNombre(datos.getNombre());
					
					respuesta.add(dto);
			}
			
			return respuesta;
	}
}
