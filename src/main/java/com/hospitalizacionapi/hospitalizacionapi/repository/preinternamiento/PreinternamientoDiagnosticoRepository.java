package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.VerPreinternamientoDiagnosticoProjection;
import com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico.PreinternamientoDiagnosticoEntity;

public interface PreinternamientoDiagnosticoRepository extends JpaRepository<PreinternamientoDiagnosticoEntity, String> {
	  @Query(value = """
		        select
		            id_diag as idDiag,
		            id_int as idInt,
		            id_ctacte as idCtacte,
		            to_char(fecha, 'dd/mm/yyyy') as fecha,
		            nvl(nombre(id_medico), ' ') as medico,
		            nvl(especialidad(id_especialidad), ' ') as esp,
		            nvl(obs, cie10 || '-' || cie(cie10)) as cie10,
		            decode(tipo, 'P', 'Presuntivo', 'D', 'Definitivo') as tipo
		        from pac_diag
		        where id_int = :idInt
		        order by fecha desc
		        """, nativeQuery = true)
	  
	List<VerPreinternamientoDiagnosticoProjection> verPreinternamientoDiagnostico(@Param("idInt") String idInt);
}
