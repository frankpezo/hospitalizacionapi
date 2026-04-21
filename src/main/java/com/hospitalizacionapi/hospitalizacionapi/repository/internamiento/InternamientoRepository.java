package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.DetalleInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

import jakarta.transaction.Transactional;

public interface InternamientoRepository extends JpaRepository<HospIntHabEntity, String> {
	@Query(value = """
	        SELECT 
              TO_CHAR(hi.fecha, 'DD/MM/YYYY') as fechaDiagnostico,
            hih.cama as cama,
            hi.nro_hab as nroHabitacion,
            p.nombre tipoHabitacion
        FROM pac_diag d
        LEFT JOIN hosp_int_hab hih ON d.id_int = hih.id_int
        LEFT JOIN hosp_int hi ON d.id_int = hi.id_int
        INNER JOIN patron p ON P.ID_SERVICIO = HI.TIPO_HAB
        WHERE d.id_int = :idInt AND P.TIPO_SERVICIO = '51' and P.ID_SERVICIO not in ('0079362','0000031','0079179','0079180')
        ORDER BY d.fecha DESC FETCH FIRST 1 ROWS ONLY
	        """, nativeQuery = true)
	
	DetalleInternamientoDto obtenerDetalleInternamiento(@Param("idInt") String idInt);
	
	//Cuando se de click en botón: FINALIZAR INTERNAMIENTO
	@Modifying
	@Transactional
	@Query(value="UPDATE hosp_int SET estado='1' WHERE id_int= :idInt", nativeQuery= true)
	int finalizarInternamientoHospInt(@Param("idInt") String idInt);
}
