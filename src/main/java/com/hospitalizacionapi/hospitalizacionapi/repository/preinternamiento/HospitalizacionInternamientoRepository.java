package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.PreInternamientoDetalleProjection;
import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento.HospitalizacionInternamientoEntity;

import jakarta.transaction.Transactional;


public interface HospitalizacionInternamientoRepository
        extends JpaRepository<HospitalizacionInternamientoEntity, String> {
		
	@Query(value = """
	        select
	            a.id_int,
	            a.id_ctacte,
	            a.id_medico,
	            a.id_especialidad,
	            a.tipo_int,
	            a.sucursal,
	            a.paquete,
	                  a.nro_hab, 
                A.tipo_hab,
	            nvl(nombre(a.id_medico), ' ') medico,
	            especialidad(a.id_especialidad) esp,
	            to_char(a.fecha_pre, 'dd/mm/yyyy') fecha_pre,
	            nvl(r.nombre, '') resp_nombre,
	            nvl(r.direc, '') resp_direc,
	            nvl(r.fono, '') resp_fono
	        from hosp_int a
	        left join hosp_int_resp r on r.id_int = a.id_int
	        where a.id_int = :idInt
	        """, nativeQuery = true)
	
	Optional<PreInternamientoDetalleProjection> obtenerDetallePorIdInt(@Param("idInt") String idInt);
	

	//Cuando se da click el botón FINALIZAR PREINTERNAMIENTO
	@Modifying
	@Transactional
	@Query(value = """
	        update hosp_int
	        set estado = '0'
	        where id_int = :idInt
	        """, nativeQuery = true)
int finalizarHospInt(@Param("idInt") String idInt);
	
	
	//Para obtener el detalle cuenta

@Query(value = "SELECT id_ctacte FROM hosp_int WHERE id_int = :idInt", nativeQuery = true)
String findIdCtacteByIdInt(@Param("idInt") String idInt);
	
}
