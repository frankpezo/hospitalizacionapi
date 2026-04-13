package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;

import java.util.List;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.VerPreinternamientoDiagnosticoProjection;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.preinternamientoDiagnosticoDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;

public interface PreinternamientoDiagnosticoImplement {
	PreinternamientoDiagnosticoEntity guardarDiagnostico(preinternamientoDiagnosticoDto dto);
	
	List<VerPreinternamientoDiagnosticoProjection> verPreinternamientoDiagnostico(String idInt);
	
	//Para cuando se da click al botón FINALIZAR PRE INTERNAMIENTO
	boolean finalizarPreinternamiento(String idInt, String idCtacte);
	
	//Eliminar elemento de la tabla preinternamiento diagnóstico
	int eliminarDiagnostico(String idInt, String idDiag);
}
