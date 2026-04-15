package com.hospitalizacionapi.hospitalizacionapi.repository.patronservicio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.patronservicio.PatronServicioEntity;

public interface PatronServicioRepository extends JpaRepository<PatronServicioEntity, String> {
		@Query(value="""
				select id_servicio,  nombre  from patron  
				where tipo_servicio= '51'  and id_servicio not in ('0079362','0000031','0079179','0079180') 
				order by nombre 
				 """, nativeQuery=true)
        List<Object[]> listarTipoHabitacionRaw();
}
