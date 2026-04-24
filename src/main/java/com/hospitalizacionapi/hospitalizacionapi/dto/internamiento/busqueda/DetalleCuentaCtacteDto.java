package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public class DetalleCuentaCtacteDto {
	private String idPersonal;
	private String idCtacte;
	private String nroCuenta;
	private String nombrePaciente;
	private String nombreTitular;
	private Double consumo;
	private Double consumo1;
	private String codggss;
	private String limite;
	private String monedaLimite;
	private String idEmpresa;
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaInicio;
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaFin;
	private String idCompania;
	private String idPlan;
	private String nombreEmpresa;
	private String nombreCompania;
	private String nombrePlan;
	private String tipoAtencion;
	private String estado;
	
	

	public DetalleCuentaCtacteDto() {}
	public DetalleCuentaCtacteDto(
			String idPersonal, String idCtacte, String nroCuenta, String nombrePaciente, String nombreTitular,
			Double consumo, Double consumo1, String codggss,String limite, String monedaLimite,
			String idEmpresa, LocalDate fechaInicio, LocalDate fechaFin, 
			String idCompania, String idPlan, String nombreEmpresa, String nombreCompania,  String nombrePlan,
			String tipoAtencion, String estado
			) {
				this.idPersonal = idPersonal; 
				this.idCtacte = idCtacte;
				this.nroCuenta = nroCuenta;
				this.nombrePaciente = nombrePaciente;
				this.nombreTitular = nombreTitular;
				this.consumo = consumo;
				this.consumo1 = consumo1;
				this.codggss = codggss;
				this.limite = limite;
				this.monedaLimite = monedaLimite;
				this.idEmpresa = idEmpresa;
				this.fechaInicio = fechaInicio;
				this.fechaFin = fechaFin;
				this.idCompania = idCompania;
				this.idPlan = idPlan;
				this.nombreEmpresa = nombreEmpresa;
				this.nombreCompania = nombreCompania;
				this.nombrePlan = nombrePlan;
				this.tipoAtencion = tipoAtencion;
				this.estado = estado; 
				
				
	}
	
	//Getters y setters
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
	
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public String getNroCuenta() {return nroCuenta; }
	public void setNroCuenta(String nroCuenta) {this.nroCuenta = nroCuenta; }
	
	public String getNombrePaciente() {return nombrePaciente; }
	public void setNombrePaciente(String nombrePaciente) {this.nombrePaciente = nombrePaciente; }
	
	public String getNombreTitular() {return nombreTitular; }
	public void setNombreTitular(String nombreTitular) {this.nombreTitular = nombreTitular; }
	
	public Double getConsumo() {return consumo; }
	public void setConsumo(Double consumo) {this.consumo = consumo; }
	
	public Double getConsumo1() {return consumo1; }
	public void setConsumo1(Double consumo1) {this.consumo1 = consumo1; }
	
	public String getCodggss() {return codggss; }
	public void setCodggss(String codggss) {this.codggss = codggss; }
	
	public String getLimite() {return limite; }
	public void setLimite(String limite) {this.limite = limite; }
	
	public String getMonedaLimite() {return monedaLimite; }
	public void setMonedaLimite(String monedaLimite) {this.monedaLimite = monedaLimite; }
	
	public String getIdEmpresa() {return idEmpresa; }
	public void setIdEmpresa(String idEmpresa) {this.idEmpresa = idEmpresa; }
	
	public LocalDate getFechaInicio() {return fechaInicio; }
	public void setFechaInicio(LocalDate fechaInicio) {this.fechaInicio = fechaInicio; }
	
	public LocalDate getFechaFin() {return fechaFin; }
	public void setFechaFin(LocalDate fechaFin) {this.fechaFin = fechaFin; }
	
	public String getIdCompania() {return idCompania; }
	public void setIdCompania(String idCompania) {this.idCompania = idCompania; }
	
	public String getIdPlan() {return idPlan; }
	public void setIdPlan(String idPlan) {this.idPlan = idPlan;}
	
	public String getNombreEmpresa() {return nombreEmpresa; }
	public void setNombreEmpresa(String nombreEmpresa) {this.nombreEmpresa = nombreEmpresa; }
	
	public String getNombreCompania() {return nombreCompania; }
	public void setNombreCompania(String nombreCompania) {this.nombreCompania = nombreCompania; }
	
	public String getNombrePlan() {return nombrePlan; }
	public void setNombrePlan(String nombrePlan) {this.nombrePlan = nombrePlan; }
	
	public String getTipoAtencion() {return tipoAtencion; }
	public void setTipoAtencion(String tipoAtencion) {this.tipoAtencion = tipoAtencion; }
	
	public String getEstado() {return estado; }
	public void setEstado(String estado) {this.estado = estado; }
	
	
}




