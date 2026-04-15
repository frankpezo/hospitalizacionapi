package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternoResponsable.HospitalizacionInternoResponsable;

public interface HospIntRespRepository  extends  JpaRepository<HospitalizacionInternoResponsable, String>{
	@Query(value = "SELECT nombre, direc, trim(nvl(fono,'X')) as fono FROM hosp_int_resp WHERE id_int = :idInt", nativeQuery = true)
    List<Object[]> findResponsableByIdInt(@Param("idInt") String idInt);
}
