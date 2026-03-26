package com.hospitalizacionapi.hospitalizacionapi.service.activarhosp;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.BusquedaPacienteRequest;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.CuentaInternamientoDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.PacienteBusquedaDto;

import com.hospitalizacionapi.hospitalizacionapi.dto.activarhop.CuentaDetalleDto;

@Service
public class ActivarHospitalizacionService {

	private final JdbcTemplate jdbcTemplate;

	public ActivarHospitalizacionService(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// Buscar por pacientes
	public List<PacienteBusquedaDto> buscarPacientes(BusquedaPacienteRequest request) {
		if (request == null || request.getModo() == null || request.getModo().isBlank()) {
			throw new IllegalArgumentException("El modo de búsqueda es obligatorio");
		}

		String modo = request.getModo().trim().toUpperCase(Locale.ROOT);

		return switch (modo) {
			case "DNI" -> buscarPorDni(request.getDni());
			case "PACIENTE" -> buscarPorPaciente(request.getApepat(), request.getApemat(), request.getNombres());
			case "CUENTA" -> buscarPorCuenta(request.getNroCuenta());
			default -> throw new IllegalArgumentException("Modo inválido. Use: DNI, PACIENTE o CUENTA");
		};
	}

	// Buscar por número de cuenta (solo hospitalización)
	private List<PacienteBusquedaDto> buscarPorCuenta(String nroCuenta) {
		if (nroCuenta == null || nroCuenta.isBlank()) {
			throw new IllegalArgumentException("El número de cuenta es obligatorio");
		}
		// Solo cuentas de hospitalización
		if (!nroCuenta.trim().startsWith("800")) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}

		String sql = """
				SELECT dp.id_personal as id_personal, TRIM(dp.apepat || ' ' || dp.apemat || ' ' || dp.nombre) AS nombre_completo, dp.numdoc as dni, cc.nro_ctacte as nro_ctacte
				FROM datos_personales dp
				LEFT JOIN ctacte_view cc
					ON cc.id_personal = dp.id_personal
				WHERE cc.nro_ctacte = ? AND cc.nro_ctacte LIKE '800%'
				""";

		List<PacienteBusquedaDto> resultado = jdbcTemplate.query(sql,
				(rs, rowNum) -> new PacienteBusquedaDto(
						rs.getString("id_personal"),
						rs.getString("nombre_completo"),
						rs.getString("dni"),
						rs.getString("nro_ctacte")),
				nroCuenta.trim());
		if (resultado.isEmpty()) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}
		return resultado;
	}

	private List<PacienteBusquedaDto> buscarPorDni(String dni) {
		if (dni == null || dni.isBlank()) {
			throw new IllegalArgumentException("El DNI es obligatorio");
		}

		String sql = """
					 SELECT dp.id_personal as id_personal, TRIM(dp.apepat || ' ' || dp.apemat || ' ' || dp.nombre) AS nombre_completo, dp.numdoc as dni, cc.nro_ctacte as nro_ctacte
					 FROM datos_personales dp
					 LEFT JOIN ctacte_view cc
						 ON cc.id_personal = dp.id_personal
					 WHERE dp.tipdoc= 'D' AND dp.numdoc= ? AND cc.nro_ctacte LIKE '800%'
				""";

		List<PacienteBusquedaDto> resultado = jdbcTemplate.query(sql,
				(rs, rowNum) -> new PacienteBusquedaDto(
						rs.getString("id_personal"),
						rs.getString("nombre_completo"),
						rs.getString("dni"),
						rs.getString("nro_ctacte")),
				dni.trim());
		if (resultado.isEmpty()) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}
		return resultado;
	}

	private List<PacienteBusquedaDto> buscarPorPaciente(String apepat, String apemat, String nombres) {
		boolean sinCriterios = (apepat == null || apepat.isBlank()) &&
				(apemat == null || apemat.isBlank()) &&
				(nombres == null || nombres.isBlank());

		if (sinCriterios) {
			throw new IllegalArgumentException("Debe enviar al menos un criterio: apPaterno, apMaterno o nombres");
		}

		StringBuilder sql = new StringBuilder("""
						SELECT dp.id_personal as id_personal,
							   TRIM(dp.APEPAT || ' ' || dp.APEMAT || ' ' || dp.NOMBRE) AS nombre_completo,
							dp.NUMDOC AS dni,
							cc.NRO_CTACTE AS nro_ctacte
						FROM datos_personales dp
						LEFT JOIN ctacte_view cc
							ON cc.id_personal = dp.id_personal
						WHERE dp.tipdoc='D'
				""");

		List<Object> params = new ArrayList<>();

		if (apepat != null && !apepat.isBlank()) {
			sql.append("AND UPPER(dp.apepat) LIKE UPPER(?)");
			params.add("%" + apepat.trim() + "%");
		}

		if (apemat != null && !apemat.isBlank()) {
			sql.append("AND UPPER(dp.apemat) LIKE UPPER(?)");
			params.add("%" + apemat.trim() + "%");
		}

		if (nombres != null && !nombres.isBlank()) {
			sql.append("AND UPPER(dp.nombre) LIKE UPPER(?)");
			params.add("%" + nombres.trim() + "%");
		}

		// Solo cuentas de hospitalización
		sql.append(" AND cc.NRO_CTACTE LIKE '800%'");
		sql.append("ORDER BY dp.apepat, dp.apemat, dp.nombre");

		List<PacienteBusquedaDto> resultado = jdbcTemplate.query(sql.toString(),
				(rs, rowNum) -> new PacienteBusquedaDto(
						rs.getString("id_personal"),
						rs.getString("nombre_completo"),
						rs.getString("dni"),
						rs.getString("nro_ctacte")),
				params.toArray());
		if (resultado.isEmpty()) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}
		return resultado;

	}

	public List<CuentaDetalleDto> buscarPorCuentaDetalle(String nroCuenta) {
		if (nroCuenta == null || nroCuenta.isBlank()) {
			throw new IllegalArgumentException("El número de cuenta es obligatorio");
		}
		// Solo cuentas de hospitalización
		if (!nroCuenta.trim().startsWith("800")) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}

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
						 cc.CODIGO_GGSS AS codigoGgss,
						 cc.LIMITE AS limite,
						 cc.CONSUMO_ACTUAL AS consumoActual
					FROM datos_personales dp
					INNER JOIN ctacte_view cc
						ON cc.id_personal = dp.id_personal
					WHERE cc.nro_ctacte = ?
				""";

		List<CuentaDetalleDto> resultado = jdbcTemplate.query(sql, (rs, rowNum) -> new CuentaDetalleDto(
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
				rs.getString("consumoActual")), nroCuenta.trim());
		if (resultado.isEmpty()) {
			throw new IllegalArgumentException("Persona no tiene cuenta de hospitalización");
		}
		return resultado;
	}

	public List<CuentaInternamientoDto> listarCuentasInternamiento(String idPersonal) {
		if (idPersonal == null || idPersonal.isBlank()) {
			throw new IllegalArgumentException("ID PERSONAL INVÁLIDO");
		}

		String sql = """
					 SELECT
					 	hi.id_int as id_int,
					 	hi.id_ctacte as id_ctacte,
					 	cc.nro_ctacte as nro_ctacte,
					 	cc.plan as plan,
					 	cc.atencion as atencion,
					 	cc.consumo as consumo,
					 	cc.compania as compania,
					 	cc.empresa as empresa
					 FROM hosp_int hi
					 INNER JOIN ctacte_view cc
					 		ON cc.id_ctacte = hi.id_ctacte
					 WHERE hi.id_personal = ?
					 ORDER BY hi.id_int DESC
				""";

		return jdbcTemplate.query(
				sql,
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

}
