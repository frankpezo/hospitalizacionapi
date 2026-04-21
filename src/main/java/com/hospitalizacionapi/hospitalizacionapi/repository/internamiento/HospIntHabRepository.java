package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

import jakarta.transaction.Transactional;

public interface HospIntHabRepository extends JpaRepository<HospIntHabEntity, String> {
	Optional<HospIntHabEntity> findByIdInt(String idInt);
	
	//Cuando se de click al botón: FINALIZAR INTERNAMIENTO 
	@Modifying
	@Transactional
	@Query(value="UPDATE hosp_int_hab SET estado ='1' WHERE id_int = :idInt AND estado = 'T'", nativeQuery=true)
	int finalizarInternamientoHospIntHab(@Param("idInt") String idInt);
}
