package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaProjection;
import com.hospitalizacionapi.hospitalizacionapi.entity.cred_ctacte.CuentaEntity;

@Repository
public interface CuentaRepository extends JpaRepository<CuentaEntity, String> {
	// Buscar por número de cuentas
	@Query(value = "SELECT id_ctacte FROM cred_ctacte WHERE REPLACE(nro_ctacte, '-', '') = REPLACE(:numeroCuenta, '-', '')", nativeQuery = true)
	List<String> findIdByNumeroCuenta(@Param("numeroCuenta") String numeroCuenta);

	// Buscar por apellidos y nombres
	// ERROR: La tabla datos_personales no tiene id_ctacte. Debes ajustar la
	// consulta para buscar en la tabla/vista correcta que relacione paciente con
	// cuenta.
	// Ejemplo: Si existe una tabla intermedia, usa esa. Si no, este método no
	// funcionará.
	// List<String> findIdByDatosPaciente(...);

	// Traer detalle de la cuenta
	@Query(value = "SELECT nro_ctacte, nom_paciente, nom_titular, nom_compania, nom_empresa, nom_plan, nom_tipo_ate, codggss2(id_personal) AS codggss, limite, consumo, fecha_ini FROM ctacte_view WHERE id_ctacte = :idCtacte", nativeQuery = true)
	List<DetalleCuentaProjection> findDetalleByIdCtacte(@Param("idCtacte") String idCtacte);
}
