package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.cred_ctacte.CuentaEntity;

public interface ModoCuentaRepository extends JpaRepository<CuentaEntity, String> {
	 
	@Query(value="""
				SELECT CC.ID_CTACTE,
					HI.ID_INT,
					CC.NRO_CTACTE
				FROM cred_ctacte cc
				INNER JOIN HOSP_INT hi ON CC.ID_CTACTE = HI.ID_CTACTE
				WHERE HI.ESTADO='1' AND  CC.NRO_CTACTE = :nroCuenta
			""", nativeQuery=true)
	List<Object[]> buscarInternamientoModoCuenta(@Param("nroCuenta") String nroCuenta);
}
