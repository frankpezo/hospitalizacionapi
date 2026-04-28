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

	
	//VERIFICAR QUE LA ID_CTACTE YA CUENTA CON INTERNAMIENTO
	@Query(value = "SELECT COUNT(1) FROM hosp_int hi WHERE hi.id_ctacte = :idCtacte AND hi.estado = '1'", nativeQuery = true)
	int countInternamientoActivo(@Param("idCtacte") String idCtacte);
	
	// Traer detalle de la cuenta
	@Query(value = """
			SELECT
			    v.nro_ctacte,
			    v.nom_paciente,
			    v.nom_titular,
			    v.nom_compania,
			    v.nom_empresa,
			    v.nom_plan,
			    v.nom_tipo_ate,
			    codggss2(v.id_personal) AS codggss,
			    v.limite,
			    v.consumo,
			    v.fecha_ini,
			    (SELECT c.id_liq_user
			       FROM cred_ctacte c
			      WHERE c.id_ctacte = v.id_ctacte) AS id_liq_user,
			    (
			        SELECT nvl(
			            (
			                SELECT x.id_int
			                FROM (
			                    SELECT hi.id_int
			                      FROM hosp_int hi
			                     WHERE hi.id_ctacte = v.id_ctacte
			                       AND nvl(hi.estado, 'T') <> '0'
			                     ORDER BY hi.fecha_pre DESC
			                ) x
			                WHERE rownum = 1
			            ),
			            (
			                SELECT y.id_int
			                FROM (
			                    SELECT hi2.id_int
			                      FROM hosp_int hi2
			                     WHERE hi2.id_ctacte = v.id_ctacte
			                     ORDER BY hi2.fecha_pre DESC
			                ) y
			                WHERE rownum = 1
			            )
			        )
			        FROM dual
			    ) AS id_int_activo
			FROM ctacte_view v
			WHERE v.id_ctacte = :idCtacte AND (
				     NOT EXISTS (
				          SELECT 1
				          FROM hosp_int hi
				          WHERE hi.id_ctacte = v.id_ctacte
					      )
				      OR EXISTS (
				          SELECT 1
				          FROM hosp_int hi
				          WHERE hi.id_ctacte = v.id_ctacte
				            AND hi.estado <> '1'
				      )
				)
			""", nativeQuery = true)
	List<DetalleCuentaProjection> findDetalleByIdCtacte(@Param("idCtacte") String idCtacte);

	// listar pacientes cuando se busca por modo PACIENTE
	@Query(value = "SELECT d.id_personal, d.apepat || ' ' || d.apemat || ' ' || d.nombre AS nombreCompleto, d.apepat, d.apemat, d.nombre "
			+
			"FROM datos_personales d " +
			"WHERE (:apPaterno IS NULL OR UPPER(d.apepat) LIKE UPPER(:apPaterno || '%')) " +
			"AND (:apMaterno IS NULL OR UPPER(d.apemat) LIKE UPPER(:apMaterno || '%')) " +
			"AND (:nombres IS NULL OR UPPER(d.nombre) LIKE UPPER('%' || :nombres || '%'))", nativeQuery = true)
	List<Object[]> buscarPacientesPorCampos(
			@Param("apPaterno") String apPaterno,
			@Param("apMaterno") String apMaterno,
			@Param("nombres") String nombres);

	// Para cuando se da click al botón FINALIZAR PRE INTERNAMIENTO
	@Modifying
	@Transactional
	@Query(value = """
			update cred_ctacte
			   set estado = '0'
			 where id_ctacte = :idCtacte
			""", nativeQuery = true)
	int finalizarCuenta(@Param("idCtacte") String idCtacte);

	
	//Para cuando se de click en botón: FINALIZAR INTERNAMIENTO
	@Modifying
	@Transactional
	@Query(value="UPDATE cred_ctacte SET estado='1' WHERE id_ctacte = :idCtacte", nativeQuery=true)
	int finalizarInternamientoCredCtacte(@Param("idCtacte") String idCtacte);


}
