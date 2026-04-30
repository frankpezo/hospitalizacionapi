package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.edicion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.edicion.ShowInternamientoIdIntDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.edicion.ShowInternamientoIdIntRepository;

@Service
public class ShowInternamientoIdIntService {
	@Autowired
	private ShowInternamientoIdIntRepository repository; 
	
	
	public List<ShowInternamientoIdIntDto> showEdicionInternamientoByIdInt(String idInt){
			List<Object[]> resultados = repository.findEditInternamientoByIdInt((idInt == null || idInt.isBlank()) ? null : idInt);
			
			return resultados.stream().map(obj->new ShowInternamientoIdIntDto(
					 obj[0] != null ? obj[0].toString() : null,
					 obj[1] != null ? obj[1].toString() : null,
					 obj[2] != null ? obj[2].toString() : null,
					 obj[3] != null ? obj[3].toString() : null,
				     obj[4] != null ? obj[4].toString() : null,
				     obj[5] != null ? obj[5].toString() : null,
				     obj[6] != null ? obj[6].toString() : null,
				     obj[7] != null ? obj[7].toString() : null,
				     obj[8] != null ? obj[8].toString() : null,
				     obj[9] != null ? obj[9].toString() : null,
				     obj[10] != null ? obj[10].toString() : null,
		    		 obj[11] != null ? obj[11].toString() : null
						    			    			    			    		 
					)).toList();
	}
}
