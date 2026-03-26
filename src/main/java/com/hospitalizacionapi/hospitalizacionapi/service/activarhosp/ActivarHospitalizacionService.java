package com.hospitalizacionapi.hospitalizacionapi.service.activarhosp;

import java.util.List;
import java.util.Locale;
import java.util.ArrayList;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.BusquedaPacienteRequest;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.CuentaInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.PacienteBusquedaDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.PacienteCuentaDetalleDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.CuentaDetalleDto;

@Service
public class ActivarHospitalizacionService {

	private final JdbcTemplate jdbcTemplate;

	public ActivarHospitalizacionService(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// ===============================
	// BUSCAR PACIENTES (ENTRY POINT)
	// ===============================
	public List<PacienteCuentaDetalleDto> buscarPacientes(BusquedaPacienteRequest request) {

		if (request == null || request.getModo() == null || request.getModo().isBlank()) {
			throw new IllegalArgumentException("El modo de búsqueda es obligatorio");
		}

		String modo = request.getModo().trim().toUpperCase(Locale.ROOT);

		return switch (modo) {
			case "DNI" -> buscarDetallePorDni(request.getDni());
			case "PACIENTE" -> buscarDetallePorPaciente(
					request.getApepat(),
					request.getApemat(),
					request.getNombres());
			case "CUENTA" -> buscarDetallePorCuenta(request.getNroCuenta());
			default -> throw new IllegalArgumentException("Modo inválido. Use: DNI, PACIENTE o CUENTA");
		};
	}

	// ===============================
	// DETALLE POR CUENTA
	// ===============================
	private List<PacienteCuentaDetalleDto> buscarDetallePorCuenta(String nroCuenta) {

		validarCuenta(nroCuenta);

		String sql = """
				SELECT dp.id_personal,
				       TRIM(dp.apepat || ' ' || dp.apemat || ' ' || dp.nombre) AS nombre_completo,
				       dp.numdoc as dni,
				       cc.nro_ctacte as nroCuenta,
				       cc.titular,
				       TO_CHAR(cc.fecha_inicio, 'DD/MM/YYYY') as fechaInicio,
				       cc.compania,
				       cc.empresa,
				       cc.plan,
				       cc.atencion,
				       cc.id_compania as codigoGGSS,
				       cc.limite,
				       cc.consumo as consumoActual
				FROM datos_personales dp
				LEFT JOIN ctacte_view cc ON cc.id_personal = dp.id_personal
				WHERE cc.nro_ctacte = ? AND cc.nro_ctacte LIKE '800%'
				""";

		List<PacienteCuentaDetalleDto> resultado = jdbcTemplate.query(sql,
				(rs, rowNum) -> {
					PacienteCuentaDetalleDto dto = new PacienteCuentaDetalleDto();
					dto.setIdPersonal(rs.getString("id_personal"));
					dto.setNombreCompleto(rs.getString("nombre_completo"));
					dto.setDni(rs.getString("dni"));
					dto.setNroCuenta(rs.getString("nroCuenta"));
					dto.setTitular(rs.getString("titular"));
					dto.setFechaInicio(rs.getString("fechaInicio"));
					dto.setCompania(rs.getString("compania"));
					dto.setEmpresa(rs.getString("empresa"));
					dto.setPlan(rs.getString("plan"));
					dto.setAtencion(rs.getString("atencion"));
					dto.setCodigoGGSS(rs.getString("codigoGGSS"));
					dto.setLimite(rs.getString("limite"));
					dto.setConsumoActual(rs.getString("consumoActual"));
					return dto;
				},
				nroCuenta.trim());

		if (resultado.isEmpty()) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}

		return resultado;
	}

	// ===============================
	// DETALLE POR DNI
	// ===============================
	private List<PacienteCuentaDetalleDto> buscarDetallePorDni(String dni) {

		if (dni == null || dni.isBlank()) {
			throw new IllegalArgumentException("El DNI es obligatorio");
		}

		String sql = """
				SELECT dp.id_personal,
				       TRIM(dp.apepat || ' ' || dp.apemat || ' ' || dp.nombre) AS nombre_completo,
				       dp.numdoc as dni,
				       cc.nro_ctacte as nroCuenta,
				       cc.titular,
				       TO_CHAR(cc.fecha_inicio, 'DD/MM/YYYY') as fechaInicio,
				       cc.compania,
				       cc.empresa,
				       cc.plan,
				       cc.atencion,
				       cc.id_compania as codigoGGSS,
				       cc.limite,
				       cc.consumo as consumoActual
				FROM datos_personales dp
				LEFT JOIN ctacte_view cc ON cc.id_personal = dp.id_personal
				WHERE dp.tipdoc = 'D' AND dp.numdoc = ? AND cc.nro_ctacte LIKE '800%'
				""";

		return jdbcTemplate.query(sql,
				(rs, rowNum) -> {
					PacienteCuentaDetalleDto dto = new PacienteCuentaDetalleDto();
					dto.setIdPersonal(rs.getString("id_personal"));
					dto.setNombreCompleto(rs.getString("nombre_completo"));
					dto.setDni(rs.getString("dni"));
					dto.setNroCuenta(rs.getString("nroCuenta"));
					dto.setTitular(rs.getString("titular"));
					dto.setFechaInicio(rs.getString("fechaInicio"));
					dto.setCompania(rs.getString("compania"));
					dto.setEmpresa(rs.getString("empresa"));
					dto.setPlan(rs.getString("plan"));
					dto.setAtencion(rs.getString("atencion"));
					dto.setCodigoGGSS(rs.getString("codigoGGSS"));
					dto.setLimite(rs.getString("limite"));
					dto.setConsumoActual(rs.getString("consumoActual"));
					return dto;
				},
				dni.trim());
	}

	// ===============================
	// DETALLE POR NOMBRE
	// ===============================
	private List<PacienteCuentaDetalleDto> buscarDetallePorPaciente(String apepat, String apemat, String nombres) {

		StringBuilder sql = new StringBuilder("""
				SELECT dp.id_personal,
				       TRIM(dp.APEPAT || ' ' || dp.APEMAT || ' ' || dp.NOMBRE) AS nombre_completo,
				       dp.NUMDOC AS dni,
				       cc.NRO_CTACTE as nroCuenta,
				       cc.titular,
				       TO_CHAR(cc.fecha_inicio, 'DD/MM/YYYY') as fechaInicio,
				       cc.compania,
				       cc.empresa,
				       cc.plan,
				       cc.atencion,
				       cc.id_compania as codigoGGSS,
				       cc.limite,
				       cc.consumo as consumoActual
				FROM datos_personales dp
				LEFT JOIN ctacte_view cc ON cc.id_personal = dp.id_personal
				WHERE dp.tipdoc='D'
				""");

		List<Object> params = new ArrayList<>();

		if (apepat != null && !apepat.isBlank()) {
			sql.append(" AND UPPER(dp.apepat) LIKE UPPER(?)");
			params.add("%" + apepat.trim() + "%");
		}

		if (apemat != null && !apemat.isBlank()) {
			sql.append(" AND UPPER(dp.apemat) LIKE UPPER(?)");
			params.add("%" + apemat.trim() + "%");
		}

		if (nombres != null && !nombres.isBlank()) {
			sql.append(" AND UPPER(dp.nombre) LIKE UPPER(?)");
			params.add("%" + nombres.trim() + "%");
		}

		sql.append(" AND cc.NRO_CTACTE LIKE '800%'");
		sql.append(" ORDER BY dp.apepat, dp.apemat, dp.nombre");

		return jdbcTemplate.query(sql.toString(),
				(rs, rowNum) -> {
					PacienteCuentaDetalleDto dto = new PacienteCuentaDetalleDto();
					dto.setIdPersonal(rs.getString("id_personal"));
					dto.setNombreCompleto(rs.getString("nombre_completo"));
					dto.setDni(rs.getString("dni"));
					dto.setNroCuenta(rs.getString("nroCuenta"));
					return dto;
				},
				params.toArray());
	}

	// ===============================
	// DETALLE FINAL DE CUENTA (LIMPIO)
	// ===============================
	public List<CuentaDetalleDto> buscarCuentaDetalle(String nroCuenta) {

		validarCuenta(nroCuenta);

		String sql = """
				SELECT
				     cc.NRO_CTACTE AS nroCuenta,
				     TO_CHAR(cc.FECHA_INICIO, 'DD/MM/YYYY') AS fechaInicio,
				     TRIM(dp.APEPAT || ' ' || dp.APEMAT || ' ' || dp.NOMBRE) AS paciente,
				     cc.TITULAR AS titular,
				     cc.COMPANIA AS compania,
				     cc.EMPRESA AS empresa,
				     cc.PLAN AS plan,
				     cc.ATENCION AS atencion,
				     cc.ID_COMPANIA AS codigoGgss,
				     cc.LIMITE AS limite,
				     cc.CONSUMO AS consumoActual
				FROM datos_personales dp
				INNER JOIN ctacte_view cc
				    ON cc.id_personal = dp.id_personal
				WHERE cc.nro_ctacte = ?
				""";

		List<CuentaDetalleDto> resultado = jdbcTemplate.query(sql,
				(rs, rowNum) -> new CuentaDetalleDto(
						rs.getString("nroCuenta"),
						rs.getString("fechaInicio"),
						rs.getString("paciente"),
						rs.getString("titular"),
						rs.getString("compania"),
						rs.getString("empresa"),
						rs.getString("plan"),
						rs.getString("atencion"),
						rs.getString("codigoGgss"),
						rs.getString("limite"),
						rs.getString("consumoActual")),
				nroCuenta.trim());

		if (resultado.isEmpty()) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}

		return resultado;
	}

	// ===============================
	// INTERNAMIENTOS
	// ===============================
	public List<CuentaInternamientoDto> listarCuentasInternamiento(String idPersonal) {

		if (idPersonal == null || idPersonal.isBlank()) {
			throw new IllegalArgumentException("ID PERSONAL INVÁLIDO");
		}

		String sql = """
				SELECT
				    hi.id_int,
				    hi.id_ctacte,
				    cc.nro_ctacte,
				    cc.plan,
				    cc.atencion,
				    cc.consumo,
				    cc.compania,
				    cc.empresa
				FROM hosp_int hi
				INNER JOIN ctacte_view cc
				    ON cc.id_ctacte = hi.id_ctacte
				WHERE hi.id_personal = ?
				ORDER BY hi.id_int DESC
				""";

		return jdbcTemplate.query(sql,
				(rs, rowNum) -> new CuentaInternamientoDto(
						rs.getString("id_int"),
						rs.getString("id_ctacte"),
						rs.getString("nro_ctacte"),
						rs.getString("plan"),
						rs.getString("atencion"),
						rs.getString("consumo"),
						rs.getString("compania"),
						rs.getString("empresa")),
				idPersonal);
	}

	// ===============================
	// VALIDACIÓN CENTRALIZADA
	// ===============================
	private void validarCuenta(String nroCuenta) {
		if (nroCuenta == null || nroCuenta.isBlank()) {
			throw new IllegalArgumentException("El número de cuenta es obligatorio");
		}
		if (!nroCuenta.trim().startsWith("800")) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}
	}
}