package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.hosp_int_hab.HospIntHabEntity;

public interface DetalleInternamientoRepository extends JpaRepository<HospIntHabEntity, String>   {
	@Query(value="""
			select 
			 id_ctacte, id_medico, nombre(id_medico) medico, to_char(fecha, 'dd/mm/yyyy') fecha, 
			 decode(tipo_int, '1', 'Por Cirugia ', '2', 'Por tratamiento','3','Obstetrico',tipo_int) tipo_int, 
			 nro_hab, to_char(hora, 'hh24:mi pm') hora, servicio(tipo_hab) tipo_hab
			from hosp_int 
			where id_int = :idInt
			""", nativeQuery = true)
	List<Object[]> findDetalleInternamientoByIdInt(@Param("idInt") String idInt);
}
