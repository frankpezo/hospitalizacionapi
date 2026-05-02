package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.busqueda;

import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda.DetalleDiagnosticosIntDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda.DetalleDiagnosticoIntRepository;

@Service
public class DetalleDiagnosticoIntService {

	@Autowired
	private DetalleDiagnosticoIntRepository repository;

	public List<DetalleDiagnosticosIntDto> showDetalleDiagnosticoByIdInt(String idInt) {
		List<Object[]> resultados = repository
				.findDiagnosticosByIdInt((idInt == null || idInt.isBlank()) ? null : idInt);

		return resultados.stream().map(obj -> new DetalleDiagnosticosIntDto(
				obj[0] != null ? obj[0].toString() : null,
				obj[1] != null ? obj[1].toString() : null,
				obj[2] != null ? obj[2].toString() : null,
				obj[3] != null ? LocalDate.parse(obj[3].toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy")) : null,
				obj[4] != null ? LocalDate.parse(obj[4].toString(), DateTimeFormatter.ofPattern("yyyyMMdd")) : null,
				obj[5] != null ? obj[5].toString() : null,
				obj[6] != null ? obj[6].toString() : null,
				obj[7] != null ? obj[7].toString() : null,
				obj[8] != null ? obj[8].toString() : null,
				obj[9] != null ? obj[9].toString() : null,
				obj[10] != null ? obj[10].toString() : null
				)).toList();
	}

}
