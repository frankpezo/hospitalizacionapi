package com.hospitalizacionapi.hospitalizacionapi.repository.liquidador;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospitalizacionapi.hospitalizacionapi.entity.liquidador.LiquidadorEntity;

public interface LiquidadorRepository extends JpaRepository<LiquidadorEntity, String> {
	@Query(value="select  id_personal,  nombre(id_personal) nombre  from datos_personales  where id_personal in (  Select  id_personal  from liquidador) order by nombre", nativeQuery=true)
	List<Object[]> listarLiquidadorRaw();
}
