package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.DetalleCuentaCtacteDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda.DetalleCuentaCtacteRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Service
public class DetalleCuentaCtacteService {
	
	@Autowired
	private DetalleCuentaCtacteRepository repository; 
	
	public List<DetalleCuentaCtacteDto> ShowDetalleCuentaCtacteById(String idCtacte){
		 List<Object[]> resultados = repository.findDetalleCuentaByICtacte(
				 	(idCtacte == null || idCtacte.isBlank()) ? null : idCtacte
				 );
		 
		return resultados.stream().map(obj -> new DetalleCuentaCtacteDto(
				// VARCHAR / CHAR
                obj[0] != null ? obj[0].toString() : null,
                obj[1] != null ? obj[1].toString() : null,
                obj[2] != null ? obj[2].toString() : null,
                obj[3] != null ? obj[3].toString() : null,
                obj[4] != null ? obj[4].toString() : null,

                // NUMBER
                obj[5] != null ? Double.parseDouble(obj[5].toString().replace(",", "")) : 0.0,
                obj[6] != null ? Double.parseDouble(obj[6].toString().replace(",", "")) : 0.0,

                // VARCHAR
                obj[7] != null ? obj[7].toString() : null,
                obj[8] != null ? obj[8].toString() : null,
                obj[9] != null ? obj[9].toString() : null,
                obj[10] != null ? obj[10].toString() : null,

                // DATE (Oracle → java.sql.Date)
                obj[11] != null ? LocalDate.parse(obj[11].toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy")): null,
                obj[12] != null ? LocalDate.parse(obj[11].toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy")): null,
                        		
                // VARCHAR
                obj[13] != null ? obj[13].toString() : null,
                obj[14] != null ? obj[14].toString() : null,
                obj[15] != null ? obj[15].toString() : null,
                obj[16] != null ? obj[16].toString() : null,
                obj[17] != null ? obj[17].toString() : null,
                obj[18] != null ? obj[18].toString() : null,
                obj[19] != null ? obj[19].toString() : null
                
				)).toList();
	}
}
