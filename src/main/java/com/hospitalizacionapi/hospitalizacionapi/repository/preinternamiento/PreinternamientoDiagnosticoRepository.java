package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;

public interface PreinternamientoDiagnosticoRepository extends JpaRepository<PreinternamientoDiagnosticoEntity, String> {
	
}
