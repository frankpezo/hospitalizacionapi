package com.hospitalizacionapi.hospitalizacionapi.repository.ciediagnostico;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.ciediagnostico.CieDiagnosticoEntity;

public interface CieDiagnosticoRepository extends JpaRepository<CieDiagnosticoEntity, String > {
	@Query(value="SELECT * FROM cie10 WHERE estado <> 0", nativeQuery=true)
	List<Object[]> listarCieDiagnosticoRaw();
		
}
