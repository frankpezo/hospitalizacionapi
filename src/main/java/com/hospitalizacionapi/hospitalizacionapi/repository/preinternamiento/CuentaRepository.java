package com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaProjection;
import com.hospitalizacionapi.hospitalizacionapi.entity.cred_ctacte.CuentaEntity;

import jakarta.transaction.Transactional;

@Repository
public interface CuentaRepository extends JpaRepository<CuentaEntity, String> {
	// Buscar por número de cuentas
	@Query(value = "SELECT id_ctacte FROM cred_ctacte WHERE REPLACE(nro_ctacte, '-', '') = REPLACE(:numeroCuenta, '-', '')", nativeQuery = true)
	List<String> findIdByNumeroCuenta(@Param("numeroCuenta") String numeroCuenta);

	// Buscar id_ctacte por apellidos y nombres del paciente (JOIN entre cred_ctacte
	// y datos_personales)
	@Query(value = "SELECT c.id_ctacte FROM cred_ctacte c JOIN datos_personales d ON c.id_personal = d.id_personal WHERE UPPER(d.apepat) LIKE UPPER(:apPaterno || '%') AND UPPER(d.apemat) LIKE UPPER(:apMaterno || '%') AND UPPER(d.nombre) LIKE UPPER('%' || :nombres || '%')", nativeQuery = true)
	List<String> findIdByDatosPaciente(@Param("apPaterno") String apPaterno, @Param("apMaterno") String apMaterno,
			@Param("nombres") String nombres);

	// Traer detalle de la cuenta
	@Query(value = "SELECT nro_ctacte, nom_paciente, nom_titular, nom_compania, nom_empresa, nom_plan, nom_tipo_ate, codggss2(id_personal) AS codggss, limite, consumo, fecha_ini FROM ctacte_view WHERE id_ctacte = :idCtacte", nativeQuery = true)
	List<DetalleCuentaProjection> findDetalleByIdCtacte(@Param("idCtacte") String idCtacte);
	
	
	// listar pacientes cuando se busca por modo PACIENTE
	@Query(value = "SELECT d.id_personal, d.apepat || ' ' || d.apemat || ' ' || d.nombre AS nombreCompleto, d.apepat, d.apemat, d.nombre " +
	        "FROM datos_personales d " +
	        "WHERE (:apPaterno IS NULL OR UPPER(d.apepat) LIKE UPPER(:apPaterno || '%')) " +
	        "AND (:apMaterno IS NULL OR UPPER(d.apemat) LIKE UPPER(:apMaterno || '%')) " +
	        "AND (:nombres IS NULL OR UPPER(d.nombre) LIKE UPPER('%' || :nombres || '%'))", nativeQuery = true)
	List<Object[]> buscarPacientesPorCampos(
	    @Param("apPaterno") String apPaterno,
	    @Param("apMaterno") String apMaterno,
	    @Param("nombres") String nombres
	);
	
	
	//Para cuando se da click al botón FINALIZAR PRE INTERNAMIENTO
	@Modifying
	@Transactional
	@Query(value = """
	    update cred_ctacte
	       set estado = '0'
	     where id_ctacte = :idCtacte
	    """, nativeQuery = true)
	int finalizarCuenta(@Param("idCtacte") String idCtacte);
}
