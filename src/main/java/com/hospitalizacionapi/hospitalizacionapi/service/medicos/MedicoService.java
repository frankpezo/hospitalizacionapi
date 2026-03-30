package com.hospitalizacionapi.hospitalizacionapi.service.medicos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.medicos.MedicoDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.medicos.MedicoRepository;

@Service
public class MedicoService {
	@Autowired
	private MedicoRepository repository; 
	
	public List<MedicoDto> listaMedicosService() {
	    List<Object[]> lista = repository.listarMedicosRaw();
	    List<MedicoDto> respuesta = new ArrayList<>();
	    for (Object[] row : lista) {
	        MedicoDto dto = new MedicoDto(
	            String.valueOf(row[0]), // idPersonal
	            String.valueOf(row[1]), // nombre
	            String.valueOf(row[2]), // codigo
	            String.valueOf(row[3])  // esp
	        );
	        respuesta.add(dto);
	    }
	    return respuesta;
	}
	
}
