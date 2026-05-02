package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;

public interface DetalleDiagnosticoIntRepository extends JpaRepository<PreinternamientoDiagnosticoEntity, String> {
	@Query(value="""
			  select
                     id_diag, id_int, id_ctacte, to_char(fecha, 'dd/mm/yyyy') fecha, to_char(fecha,'yyyymmdd') fecha_ord, id_especialidad,especialidad(id_especialidad) especialidad ,id_medico,nombre(id_medico) medico, 
                     nvl(obs,cie10||'-'||cie(cie10)) cie10,  decode(tipo, 'P', 'Presuntivo', 'D', 'Definitivo') tipo
             from pac_diag    
			 where id_int =:idInt
			 order by fecha_ord
			""", nativeQuery = true)
	List<Object[]> findDiagnosticosByIdInt(@Param("idInt") String idCtacte);
}
