package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.DetalleInternamientoIdIntDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda.DetalleInternamientoRepository;

@Service
public class DetalleInternamientoService {
	
	@Autowired
	private DetalleInternamientoRepository repository; 
	
	public List<DetalleInternamientoIdIntDto> showDetalleInternamientoByIdInt(String idInt){
		List<Object[]> resultados = repository.findDetalleInternamientoByIdInt((idInt == null || idInt.isBlank()) ? null : idInt);
		
		return resultados.stream().map(obj -> new  DetalleInternamientoIdIntDto(
				 obj[0] != null ? obj[0].toString() : null,
			     obj[1] != null ? obj[1].toString() : null,
			     obj[2] != null ? obj[2].toString() : null,
			     obj[3] != null ? LocalDate.parse(obj[3].toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy")): null,
			     obj[4] != null ? obj[4].toString() : null,
			     obj[5] != null ? obj[5].toString() : null,
			     obj[6] != null ? LocalTime.parse(obj[6].toString().toUpperCase(), DateTimeFormatter.ofPattern("hh:mm a", java.util.Locale.ENGLISH)): null,
			     obj[7] != null ? obj[7].toString() : null,
			     obj[8] != null ? obj[8].toString() : null
				)).toList();
	}
}
