package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternamiento.HospitalizacionInternamientoEntity;

public interface PreinternamientoPendienteRepository extends JpaRepository<HospitalizacionInternamientoEntity, String>{
	@Query(value = """
	        SELECT
	            a.sucursal,
	            a.id_int,
	            b.nro_ctacte AS cta,
	            nombre(b.id_personal) AS paciente,
	            nvl(nombre(a.id_medico), ' ') AS medico,
	            nvl(especialidad(a.id_especialidad), ' ') AS especialidad,
	            to_char(a.fecha_pre,'dd/mm/yyyy') || ' ' || nom_cia(b.id_compania) AS fecha,
	            to_char(a.fecha_pre,'yyyymmdd') AS fecha_ord,
	            nvl(login(a.user_pre), ' ') AS login
	        FROM hosp_int a
	        JOIN cred_ctacte b ON a.id_ctacte = b.id_ctacte
	        WHERE a.estado = '0'
	        ORDER BY to_char(a.fecha_pre,'yyyymmdd') DESC, nombre(b.id_personal) ASC
	        """, nativeQuery = true)
	    List<Object[]> listarPreinternamientosPendientesRaw();
}
