package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.ModoPacienteDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda.ModoPacienteRepository;

@Service
public class ModoPacienteService {
	
		@Autowired
		private ModoPacienteRepository repository;
		
		public List<ModoPacienteDto> buscarInternamientoPaciente(String apepat, String apemat, String nombres){
			List<Object[]> resultados = repository.buscarInternamientoModoPaciente(
					(apepat == null || apepat.isBlank()) ? null : apepat,
				            (apemat == null || apemat.isBlank()) ? null : apemat,
				            (nombres == null || nombres.isBlank()) ? null : nombres
					);
			
			return resultados.stream().map(obj -> new ModoPacienteDto(
	                (String) obj[0],
	                (String) obj[1],
	                (String) obj[2],
	                (String) obj[3],
	                (String) obj[4],
	                (String) obj[5],
	                (String) obj[6], 
	                (String) obj[7]
	        )).toList();
		}
}
