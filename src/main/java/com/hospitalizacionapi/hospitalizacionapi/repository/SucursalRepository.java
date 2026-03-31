package com.hospitalizacionapi.hospitalizacionapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.sucursal.SucursalEntity;

public interface SucursalRepository extends JpaRepository<SucursalEntity, String>{
	@Query(value="SELECT * FROM sucurs WHERE numero <> 2 ORDER BY numero", nativeQuery=true)
	List<SucursalEntity> listaSucursal();
}
