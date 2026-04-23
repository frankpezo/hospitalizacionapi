package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospitalizacionapi.hospitalizacionapi.entity.datosPersonalesEntity.DatosPersonalesEntity;

@Repository
public interface ModoPacienteRepository extends JpaRepository<DatosPersonalesEntity, String>{
	
	//Búsqueda internamiento modo PACIENTE
	@Query(value="""
        SELECT 
            d.id_personal,
            cc.nro_ctacte,
            d.apepat || ' ' || d.apemat || ' ' || d.nombre AS nombreCompleto,
            d.apepat,
            d.apemat,
            d.nombre,
            cc.id_ctacte,
            hi.id_int
        FROM datos_personales d
        INNER JOIN cred_ctacte cc ON d.id_personal = cc.id_personal
        INNER JOIN hosp_int hi ON hi.id_ctacte = cc.id_ctacte
        WHERE 
           (:apPaterno IS NULL OR UPPER(d.apepat) LIKE UPPER(:apPaterno || '%'))
        AND (:apMaterno IS NULL OR UPPER(d.apemat) LIKE UPPER(:apMaterno || '%'))
        AND (:nombres IS NULL OR UPPER(d.nombre) LIKE UPPER('%' || :nombres || '%'))
        AND cc.estado = '1'
        AND hi.estado = '1'
        """, nativeQuery = true)
	
	List<Object[]> buscarInternamientoModoPaciente(
			@Param("apPaterno") String apPaterno,
			@Param("apMaterno") String apMaterno,
			@Param("nombres") String nombres);
	
	

}
