package com.hospitalizacionapi.hospitalizacionapi.service.internamiento;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.PreinternamientoPendienteDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.PreinternamientoPendienteRepository;


@Service
public class PreinternaminetoPendienteService {
	 
	@Autowired
	private PreinternamientoPendienteRepository repository; 
	
	public List<PreinternamientoPendienteDto> listarPendientes(){
		 List<Object[]> lista = repository.listarPreinternamientosPendientesRaw();
		 List<PreinternamientoPendienteDto> respuesta = new ArrayList<>();
		 
		 for(Object[] row : lista) {
			 PreinternamientoPendienteDto dto = new PreinternamientoPendienteDto();
			 dto.setSucursal(row[0] != null ? String.valueOf(row[0]) : "");
			 dto.setIdInt(row[1] != null ? String.valueOf(row[1]) : "");
			 dto.setCtacte(row[2] != null ? String.valueOf(row[2]) : "");
			 dto.setPaciente(row[3] != null ? String.valueOf(row[3]) : "");
			 dto.setMedico(row[4] != null ? String.valueOf(row[4]) : "");
			 dto.setEspecialidad(row[5] != null ? String.valueOf(row[5]) : "");
			 dto.setFechaPreIntCia(row[6] != null ? String.valueOf(row[6]) : "");
			 dto.setFechaOrd(row[7] != null ? String.valueOf(row[7]) : "");
			 dto.setLogin(row[8] != null ? String.valueOf(row[8]) : "");
			 
			 respuesta.add(dto); 
		 }
		
		 return respuesta; 
	}

}
