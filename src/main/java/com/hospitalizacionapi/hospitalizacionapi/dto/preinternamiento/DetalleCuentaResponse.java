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
		private String idIntActivo;
		private String idLiqUser;
		private String idMedico;
		private String idEspecialidad;
		private String tipoInt;
		private String sucursal;
		private String paquetePreinternamiento;
		private String responsableNombre;
		private String responsableDirec;
		private String responsableFono;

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

		public String getIdIntActivo() {
			return idIntActivo;
		}

		public void setIdIntActivo(String idIntActivo) {
			this.idIntActivo = idIntActivo;
		}

		public String getIdLiqUser() {
			return idLiqUser;
		}

		public void setIdLiqUser(String idLiqUser) {
			this.idLiqUser = idLiqUser;
		}

		public String getIdMedico() {
			return idMedico;
		}

		public void setIdMedico(String idMedico) {
			this.idMedico = idMedico;
		}

		public String getIdEspecialidad() {
			return idEspecialidad;
		}

		public void setIdEspecialidad(String idEspecialidad) {
			this.idEspecialidad = idEspecialidad;
		}

		public String getTipoInt() {
			return tipoInt;
		}

		public void setTipoInt(String tipoInt) {
			this.tipoInt = tipoInt;
		}

		public String getSucursal() {
			return sucursal;
		}

		public void setSucursal(String sucursal) {
			this.sucursal = sucursal;
		}

		public String getPaquetePreinternamiento() {
			return paquetePreinternamiento;
		}

		public void setPaquetePreinternamiento(String paquetePreinternamiento) {
			this.paquetePreinternamiento = paquetePreinternamiento;
		}

		public String getResponsableNombre() {
			return responsableNombre;
		}

		public void setResponsableNombre(String responsableNombre) {
			this.responsableNombre = responsableNombre;
		}

		public String getResponsableDirec() {
			return responsableDirec;
		}

		public void setResponsableDirec(String responsableDirec) {
			this.responsableDirec = responsableDirec;
		}

		public String getResponsableFono() {
			return responsableFono;
		}

		public void setResponsableFono(String responsableFono) {
			this.responsableFono = responsableFono;
		}
	}
}
