package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.edicion;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

public interface ShowInternamientoIdIntRepository extends JpaRepository<HospIntHabEntity,String> {
		@Query(value="""
			  select 
				 	hi. id_ctacte, hi.id_int,  HI.ID_ESPECIALIDAD, especialidad( HI.ID_ESPECIALIDAD) especialidad , hi.id_medico, nombre(hi.id_medico) medico, 
				  	hi.tipo_int,CC.PAQUETE, HI.SUCURSAL  ,hi.nro_hab,  
		            hi.tipo_hab, HB.CAMA
			  from hosp_int  hi
			  inner join hosp_int_hab hb ON HB.ID_INT = HI.ID_INT
			  inner join cred_ctacte cc ON CC.ID_CTACTE = HI.ID_CTACTE
			  where hi.id_int = :idInt
				""", nativeQuery=true)
		List<Object[]> findEditInternamientoByIdInt(@Param("idInt") String idInt);
		
		
}
