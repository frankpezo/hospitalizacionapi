package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class DetalleDiagnosticosIntDto {
	private String idDiag;
	private String idInt;
	private String idCtacte;
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fecha;
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fechaOrd;
	private String medico;
	private String cie10;
	private String tipo;
	
	public DetalleDiagnosticosIntDto(){}
	public DetalleDiagnosticosIntDto(String idDiag, String idInt, String idCtacte, LocalDate fecha, LocalDate fechaOrd, String medico, String cie10, String tipo){
			this.idDiag = idDiag;
			this.idInt = idInt;
			this.idCtacte = idCtacte;
			this.fecha = fecha;
			this.fechaOrd = fechaOrd;
			this.medico = medico;
			this.cie10 = cie10;
			this.tipo = tipo;
	}
	
	//Getters y setters
	public String getIdDiag() {return idDiag; }
	public void setIdDiag(String idDiag) {this.idDiag = idDiag; }
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public LocalDate getFecha() {return fecha; }
	public void setFecha(LocalDate fecha) {this.fecha = fecha; }
	
	public LocalDate getFechaOrd() {return fechaOrd; }
	public void setFechaOrd(LocalDate fechaOrd) {this.fechaOrd = fechaOrd; }
	
	public String getMedico() {return medico; }
	public void setMedico(String medico) {this.medico = medico;}
	
	public String getCie() {return cie10;}
	public void setCie(String cie10) {this.cie10 = cie10; }
	
	public String getTipo() {return tipo; }
	public void setTipo(String tipo) {this.tipo = tipo;  }
	
}
