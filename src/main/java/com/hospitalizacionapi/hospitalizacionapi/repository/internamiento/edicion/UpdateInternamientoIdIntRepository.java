package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.edicion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

public interface UpdateInternamientoIdIntRepository extends JpaRepository<HospIntHabEntity, String> {
	
	//UPDATE HOSP_INT
		@Modifying
		@Query(value="""
					UPDATE hosp_int
					SET 
						id_especialidad= :idEspecialidad,
						id_medico= :idMedico,
						tipo_int= :tipoInt, 
						sucursal= :sucursal, 
						nro_hab= :nroHab, 
						tipo_hab= :tipoHab
					 WHERE id_int = :idInt
				""", nativeQuery= true)
		int updateHospIntByIdInt(
				@Param("idEspecialidad") String idEspecialidad, 
				@Param("idMedico") String idMedico, 
				@Param("tipoInt") String tipoInt, 
				@Param("sucursal") String sucursal, 
				@Param("nroHab") String nroHab, 
				@Param("tipoHab") String tipoHab, 
				@Param("idInt") String idInt
				);
		
	//UPDATE HOSP_INT_HAB
		@Modifying
		@Query(value="""
					UPDATE hosp_int_hab
					SET 
						cama= :cama
					 WHERE id_int = :idInt
				""", nativeQuery= true)
		int updateHospIntHabByIdInt(@Param("cama") String cama, @Param("idInt") String idInt);
		
		
	//UPDATE CRED_CTACTE	
		
		@Modifying
		@Query(value="""
		UPDATE cred_ctacte
				SET paquete = :paquete
		 WHERE id_ctacte = :idCtacte
				""", nativeQuery= true)
		int updateCtactetByIdCtacte(@Param("paquete") String paquete, @Param("idCtacte") String idCtacte);
		
		
	// UPDATE ESTADO DIAGNOSTICOS
		@Modifying
		@Query(value="""
					 UPDATE pac_diag
				     SET estado='1'
				     WHERE id_int = :idInt
				""", nativeQuery= true)
		int updatePacDiagEstado( @Param("idInt") String idInt);
}
