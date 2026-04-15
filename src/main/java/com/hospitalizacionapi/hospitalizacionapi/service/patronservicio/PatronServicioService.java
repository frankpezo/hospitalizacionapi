package com.hospitalizacionapi.hospitalizacionapi.service.patronservicio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.patronservicio.PatronServicioDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.patronservicio.PatronServicioRepository;

@Service
public class PatronServicioService {
	 
	@Autowired
	private PatronServicioRepository repository; 
	
	public List<PatronServicioDto> listaTipoHabitacionService(){
		List<Object[]> lista = repository.listarTipoHabitacionRaw();
		List<PatronServicioDto> respuesta = new ArrayList<>();
		
		for(Object[] row : lista) {
			PatronServicioDto dto = new PatronServicioDto(
					String.valueOf(row[0]), //id_servicio
					String.valueOf(row[1]) //nombre
					);
			respuesta.add(dto);
		}
		return respuesta; 
	}
}
