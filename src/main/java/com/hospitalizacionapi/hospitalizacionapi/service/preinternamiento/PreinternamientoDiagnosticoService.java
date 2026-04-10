package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.VerPreinternamientoDiagnosticoProjection;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.preinternamientoDiagnosticoDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.PreinternamientoDiagnosticoImplement;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.PreinternamientoDiagnosticoRepository;

import jakarta.transaction.Transactional;

@Service
public class PreinternamientoDiagnosticoService implements PreinternamientoDiagnosticoImplement{
	private final PreinternamientoDiagnosticoRepository repository;
	
	public  PreinternamientoDiagnosticoService(PreinternamientoDiagnosticoRepository repository) {
				this.repository = repository; 
	}
	
	
	//Registro de form diagnóstico 
	@Override
    @Transactional
	public PreinternamientoDiagnosticoEntity guardarDiagnostico(preinternamientoDiagnosticoDto dto) {
		PreinternamientoDiagnosticoEntity entity = new PreinternamientoDiagnosticoEntity();
		
		String idDiag = dto.getIdDiag();
		if(idDiag== null || idDiag.isBlank()) {
		     idDiag = String.valueOf(System.currentTimeMillis());
		     
		}
		entity.setIdDiag(idDiag);
	     entity.setIdInt(dto.getIdInt());
	     entity.setIdCtacte(dto.getIdCtacte());
	     entity.setFecha(dto.getFecha());
	     entity.setIdMedico(dto.getIdMedico());
	     entity.setCie10(dto.getCie10());
	     entity.setTipo(dto.getTipo());
	     entity.setEstado("T");
	     entity.setObs(dto.getObs());
	     entity.setIdPersonalUser(dto.getIdPersonalUser());
	     entity.setIdEspecialidad(dto.getIdEspecialidad());
	     entity.setPunto(dto.getPunto());
	     
	     return repository.save(entity);
	}
	
	
	//Visualización de los diágnostico registrados
		public List<VerPreinternamientoDiagnosticoProjection> verPreinternamientoDiagnostico(String idInt){
			 if (idInt == null || idInt.isBlank()) {
		            throw new IllegalArgumentException("Debe enviar idInt");
		        }
			 
			 return repository.verPreinternamientoDiagnostico(idInt);
		}
	
	
}
