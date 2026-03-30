package com.hospitalizacionapi.hospitalizacionapi.repository.especialidades;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.especialidades.EspecialidadesEntity;

public interface EspecialidadesRepository extends JpaRepository<EspecialidadesEntity, String> {
	@Query(value="SELECT id_especialidad, nombre FROM adm_especialidades", nativeQuery=true)
	List<EspecialidadesEntity> listarEspecialidades();
	
	
	
}