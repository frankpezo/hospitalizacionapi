package com.hospitalizacionapi.hospitalizacionapi.service.internamiento;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.response.ResponsableInternamientoResponse;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.HospIntRespRepository;


@Service
public class HospIntRespService {
	
	@Autowired
	private HospIntRespRepository repository; 
	
	public ResponsableInternamientoResponse getResponsableVByIdInt(String idInt) {
	    List<Object[]> results = repository.findResponsableByIdInt(idInt);
	    if (results == null || results.isEmpty()) return null;
	    Object[] result = results.get(0);
	    ResponsableInternamientoResponse dto = new ResponsableInternamientoResponse();
	    dto.setNombre(result.length > 0 && result[0] != null ? result[0].toString() : null);
	    dto.setDireccion(result.length > 1 && result[1] != null ? result[1].toString() : null);
	    dto.setTelefono(result.length > 2 && result[2] != null ? result[2].toString() : null);
	    return dto;
	}
}
