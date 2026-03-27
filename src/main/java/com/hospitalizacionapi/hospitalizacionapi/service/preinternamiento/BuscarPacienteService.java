package com.hospitalizacionapi.hospitalizacionapi.service.preinternamiento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.BuscarPacienteRequest;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaProjection;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaResponse;
import com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento.DetalleCuentaResponse.DetalleCuenta;
import com.hospitalizacionapi.hospitalizacionapi.repository.preinternamiento.CuentaRepository;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class BuscarPacienteService {
	@Autowired
	private CuentaRepository cuentaRepository;

	public DetalleCuentaResponse buscar(BuscarPacienteRequest request) {
		String idCtacte = null;
		if ("CUENTA".equalsIgnoreCase(request.getModo())) {
			var ids = cuentaRepository.findIdByNumeroCuenta(request.getNumeroCuenta());
			if (ids != null && !ids.isEmpty()) {
				idCtacte = ids.get(0); // Toma el primer resultado
			}
		} else if ("PACIENTE".equalsIgnoreCase(request.getModo())) {
			var ids = cuentaRepository.findIdByDatosPaciente(
					request.getApepat(),
					request.getApemat(),
					request.getNombres());
			if (ids != null && !ids.isEmpty()) {
				idCtacte = ids.get(0); // Toma el primer resultado
			}
		}

		DetalleCuentaResponse response = new DetalleCuentaResponse();
		if (idCtacte != null) {
			var detalles = cuentaRepository.findDetalleByIdCtacte(idCtacte);
			if (detalles != null && !detalles.isEmpty()) {
				DetalleCuentaProjection detalle = detalles.get(0); // Toma el primer resultado
				DetalleCuenta dto = new DetalleCuenta();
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
