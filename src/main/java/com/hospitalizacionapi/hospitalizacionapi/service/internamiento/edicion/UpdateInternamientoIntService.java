package com.hospitalizacionapi.hospitalizacionapi.service.internamiento.edicion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.edicion.UpdateInternamientoIdIntDto;
import com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.edicion.UpdateInternamientoIdIntRepository;

import jakarta.transaction.Transactional;

@Service
public class UpdateInternamientoIntService {
	
	@Autowired
	UpdateInternamientoIdIntRepository repository; 
	
	@Transactional
	public void actualizarInternamiento(UpdateInternamientoIdIntDto dto) {
		
			//Validación en caso idCtacte e idInt vacío
			 if(dto.getIdInt() == null || dto.getIdInt().isBlank()) {
				 throw new IllegalArgumentException("idInt no puede ser nulo o vacío");
			 }
			 
			 if(dto.getIdCtacte() ==  null || dto.getIdCtacte().isBlank()) {
				 throw new IllegalArgumentException("idCtacte no puede ser nulo o vacío");
			 }
			 
		//Actualizacíon de las ablas
			int rowsHospInt = repository.updateHospIntByIdInt(
					dto.getIdEspecialidad(), 
					dto.getIdMedico(),
					dto.getTipoInt(), 
					dto.getSucursal(), 
					dto.getNroHab(), 
					dto.getTipoHab(), 
					dto.getIdInt()
					);
			
			int rowsHospIntHab = repository.updateHospIntHabByIdInt(
					dto.getCama(), 
					dto.getIdInt()
					);
			
			int rowsCtacte = repository.updateCtactetByIdCtacte(
					dto.getPaquete(), 
					dto.getIdCtacte()
					);
			
			int rowsPacDiag = repository.updatePacDiagEstado(dto.getIdInt());
			//Validación de resultados, si uno falla se cancela todas 
			if(rowsHospInt == 0 || rowsHospIntHab == 0 || rowsCtacte == 0  || rowsPacDiag == 0) {
				throw new RuntimeException("Error al actualizar internamiento");
			}
			
	}
	
}
