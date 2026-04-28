package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.PacienteResumenDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.BuscarPacienteRequest;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaProjection;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaResponse;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaResponse.DetalleCuenta;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.PreinternamientoDetalleResponse;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.CuentaRepository;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class BuscarPacienteService {
	@Autowired
	private CuentaRepository cuentaRepository;

	@Autowired
	private PreInternamientoDetalleService preInternamientoDetalleService;

	public DetalleCuentaResponse buscar(BuscarPacienteRequest request) {
		String idCtacte = null;
		DetalleCuentaResponse response = new DetalleCuentaResponse();

		if ("CUENTA".equalsIgnoreCase(request.getModo())) {
			var ids = cuentaRepository.findIdByNumeroCuenta(request.getNumeroCuenta());
			if (ids != null && !ids.isEmpty()) {
				idCtacte = ids.get(0); // Toma el primer resultado
			}
		} else if ("PACIENTE".equalsIgnoreCase(request.getModo())) {
			// Filtrado flexible: si el campo viene vacío, pásalo como null
			String apPaterno = (request.getApepat() == null || request.getApepat().isBlank()) ? null
					: request.getApepat();
			String apMaterno = (request.getApemat() == null || request.getApemat().isBlank()) ? null
					: request.getApemat();
			String nombres = (request.getNombres() == null || request.getNombres().isBlank()) ? null
					: request.getNombres();

			var pacientes = cuentaRepository.buscarPacientesPorCampos(apPaterno, apMaterno, nombres);

			if (pacientes == null || pacientes.isEmpty()) {
				response.setEstado("error");
				response.setMensaje("No se encontraron pacientes.");
				return response;
			}
			if (pacientes.size() > 1) {
				List<PacienteResumenDto> lista = new ArrayList<>();
				for (Object[] row : pacientes) {
					PacienteResumenDto dto = new PacienteResumenDto();
					dto.setIdPersonal(row[0].toString());
					dto.setNombreCompleto(row[1].toString());
					dto.setApepat(row[2] != null ? row[2].toString() : "");
					dto.setApemat(row[3] != null ? row[3].toString() : "");
					dto.setNombres(row[4] != null ? row[4].toString() : "");
					lista.add(dto);
				}
				response.setEstado("success");
				response.setPacientes(lista);
				return response;
			}
			// Si hay solo uno, busca el detalle de la cuenta como ya tienes
			// Si hay solo uno, busca el detalle de la cuenta
			var ids = cuentaRepository.findIdByDatosPaciente(apPaterno, apMaterno, nombres);
			if (ids != null && !ids.isEmpty()) {
				idCtacte = ids.get(0);
			}
		}

		// DetalleCuentaResponse response = new DetalleCuentaResponse();
		if (idCtacte != null) {
			
			//Verificamos que la cuenta ya tenga internamineto registrado
			if (cuentaRepository.countInternamientoActivo(idCtacte) > 0) {
		        response.setEstado("alert");
		        response.setMensaje("Paciente y/o cuenta ya tiene internamiento");
		        return response;
		    }

			var detalles = cuentaRepository.findDetalleByIdCtacte(idCtacte);
			if (detalles != null && !detalles.isEmpty()) {
				DetalleCuentaProjection detalle = detalles.get(0); // Toma el primer resultado
				String nroCuenta = detalle.getNro_ctacte();
			    if (nroCuenta == null || !nroCuenta.startsWith("800")) {
			        response.setEstado("error");
			        response.setMensaje("Paciente no tiene cuenta de hospitalización");
			        return response;
			    }

				DetalleCuenta dto = new DetalleCuenta();
				dto.setIdCtacte(idCtacte);
				dto.setNumeroCuenta(detalle.getNro_ctacte());
				dto.setPaciente(detalle.getNom_paciente());
				dto.setTitular(detalle.getNom_titular());
				dto.setCompania(detalle.getNom_compania());
				dto.setEmpresa(detalle.getNom_empresa());
				dto.setPlan(detalle.getNom_plan());
				dto.setAtencion(detalle.getNom_tipo_ate());
				dto.setCodigoGGSS(detalle.getCodggss());
				dto.setLimite(detalle.getLimite());
				dto.setConsumoActual(detalle.getConsumo());
				LocalDateTime fechaIni = detalle.getFecha_ini();
				String fechaIniStr = fechaIni != null
						? fechaIni.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
						: null;
				dto.setFechaInicio(fechaIniStr);

				dto.setIdIntActivo(detalle.getId_int_activo());
				dto.setIdLiqUser(detalle.getId_liq_user());

				String idIntActivo = detalle.getId_int_activo();
				if (idIntActivo != null && !idIntActivo.isBlank()) {
					try {
						PreinternamientoDetalleResponse pre = preInternamientoDetalleService
								.obtenerPorIdInt(idIntActivo);
						dto.setIdMedico(pre.getIdMedico());
						dto.setIdEspecialidad(pre.getIdEspecialidad());
						dto.setTipoInt(pre.getTipoInt());
						dto.setSucursal(pre.getSucursal());
						dto.setPaquetePreinternamiento(pre.getPaquete());
						dto.setResponsableNombre(pre.getResponsableNombre());
						dto.setResponsableDirec(pre.getResponsableDirec());
						dto.setResponsableFono(pre.getResponsableFono());
					} catch (Exception ignored) {
						// Si el detalle del preinternamiento falla, igual devolvemos detalle de cuenta.
					}
				}

				response.setEstado("success");
				response.setDetalle(dto);
				return response;
			}
		}

		response.setEstado("error");
		response.setMensaje("Paciente no tiene cuenta de hospitalización");
		return response;
	}
}
