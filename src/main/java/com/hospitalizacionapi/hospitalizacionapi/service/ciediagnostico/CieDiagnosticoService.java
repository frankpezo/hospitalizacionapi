package com.hospitalizacionapi.hospitalizacionapi.service.ciediagnostico;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.ciediagnostico.CieDiagnosticoDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.ciediagnostico.CieDiagnosticoRepository;

@Service
public class CieDiagnosticoService {
	
	@Autowired
	private CieDiagnosticoRepository repository; 
	
	public List<CieDiagnosticoDto> listaCieDiagnosticoService(){
		 List<Object[]> lista = repository.listarCieDiagnosticoRaw();
		 List<CieDiagnosticoDto> respuesta = new ArrayList<>();
		 
		 for(Object[] row : lista) {
			 CieDiagnosticoDto dto = new CieDiagnosticoDto(
				String.valueOf(row[0]), //Codigo
				String.valueOf(row[1]) //Nombre
					 );
			respuesta.add(dto);
		 }
		 return respuesta; 
	}
}
