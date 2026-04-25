package com.hospitalizacionapi.hospitalizacionapi.repository.internamiento.busqueda;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hospitalizacionapi.hospitalizacionapi.entity.cred_ctacte.CuentaEntity;

public interface DetalleCuentaCtacteRepository extends JpaRepository<CuentaEntity, String> {
   @Query(value = """
         	  select
          id_personal, id_ctacte,  nro_ctacte,  nvl(nom_paciente,' ') nom_paciente, nvl(nom_titular,' ') nom_titular,
           nvl(to_char(consumo), '0.00') consumo,  to_char(nvl(consumo_cta(id_ctacte),0),'9999,990.99') consumo1, nvl(codggss2(id_personal),' ') codggss, nvl(to_char(limite),  ' ') limite, nvl(moneda_limite,' ' ) moneda_limite,
            nvl(id_empresa,' ') id_empresa, to_char(fecha_ini,'dd/mm/yyyy') fecha_ini, to_char(fecha_fin,'dd/mm/yyyy') fecha_fin,
            id_compania, id_plan, nvl(nom_empresa,' ') nom_empresa, nom_compania, plan(id_plan) nom_plan,nom_tipo_ate, estado  from ctacte_view
         where id_ctacte = :idCtacte  AND  nom_plan IS NOT NULL AND NOM_TIPO_ATE IS NOT NULL
         """, nativeQuery = true)
   List<Object[]> findDetalleCuentaByICtacte(@Param("idCtacte") String idCtacte);

}
