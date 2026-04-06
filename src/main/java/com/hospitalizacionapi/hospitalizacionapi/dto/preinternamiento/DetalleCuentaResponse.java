package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

import java.util.List;

import com.hospitalizacionapi.hospitalizacionapi.dto.PacienteResumenDto;

public class DetalleCuentaResponse {
	private String estado; // success o error
	private String mensaje;
	private DetalleCuenta detalle;
	private List<PacienteResumenDto> pacientes;

	// Getters y Setters
	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public DetalleCuenta getDetalle() {
		return detalle;
	}

	public void setDetalle(DetalleCuenta detalle) {
		this.detalle = detalle;
	}

	public List<PacienteResumenDto> getPacientes() {
		return pacientes;
	}

	public void setPacientes(List<PacienteResumenDto> pacientes) {
		this.pacientes = pacientes;
	}

	// class Interna
	public static class DetalleCuenta {
		private String idCtacte;
		private String numeroCuenta;
		private String paciente;
		private String titular;
		private String compania;
		private String empresa;
		private String plan;
		private String atencion;
		private String codigoGGSS;
		private String limite;
		private String consumoActual;
		private String fechaInicio;

		// Getters y Setters
		public String getIdCtacte() {
			return idCtacte;
		}

		public void setIdCtacte(String idCtacte) {
			this.idCtacte = idCtacte;
		}

		public String getNumeroCuenta() {
			return numeroCuenta;
		}

		public void setNumeroCuenta(String numeroCuenta) {
			this.numeroCuenta = numeroCuenta;
		}

		public String getPaciente() {
			return paciente;
		}

		public void setPaciente(String paciente) {
			this.paciente = paciente;
		}

		public String getTitular() {
			return titular;
		}

		public void setTitular(String titular) {
			this.titular = titular;
		}

		public String getCompania() {
			return compania;
		}

		public void setCompania(String compania) {
			this.compania = compania;
		}

		public String getEmpresa() {
			return empresa;
		}

		public void setEmpresa(String empresa) {
			this.empresa = empresa;
		}

		public String getPlan() {
			return plan;
		}

		public void setPlan(String plan) {
			this.plan = plan;
		}

		public String getAtencion() {
			return atencion;
		}

		public void setAtencion(String atencion) {
			this.atencion = atencion;
		}

		public String getCodigoGGSS() {
			return codigoGGSS;
		}

		public void setCodigoGGSS(String codigoGGSS) {
			this.codigoGGSS = codigoGGSS;
		}

		public String getLimite() {
			return limite;
		}

		public void setLimite(String limite) {
			this.limite = limite;
		}

		public String getConsumoActual() {
			return consumoActual;
		}

		public void setConsumoActual(String consumoActual) {
			this.consumoActual = consumoActual;
		}

		public String getFechaInicio() {
			return fechaInicio;
		}

		public void setFechaInicio(String fechaInicio) {
			this.fechaInicio = fechaInicio;
		}
	}
}
