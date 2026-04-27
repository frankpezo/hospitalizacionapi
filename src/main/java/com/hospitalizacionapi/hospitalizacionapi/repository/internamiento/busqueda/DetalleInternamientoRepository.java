package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

public interface DetalleInternamientoRepository extends JpaRepository<HospIntHabEntity, String>   {
	@Query(value="""
			select hi. id_ctacte, hi.id_medico, nombre(hi.id_medico) medico, to_char(hi.fecha, 'dd/mm/yyyy') fecha, decode(hi.tipo_int, '1', 'Por Cirugia ', '2', 'Por tratamiento','3','Obstetrico', hi.tipo_int) tipo_int, hi.nro_hab,  
                to_char(hi.hora, 'hh24:mi pm') hora, servicio(hi.tipo_hab) tipo_hab, HB.CAMA
      from hosp_int  hi
      inner join hosp_int_hab hb ON HB.ID_INT = HI.ID_INT
     where hi.id_int = :idInt
			""", nativeQuery = true)
	List<Object[]> findDetalleInternamientoByIdInt(@Param("idInt") String idInt);
}
