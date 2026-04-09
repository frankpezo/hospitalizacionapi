package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

import java.time.LocalDate;

public class preinternamientoDiagnosticoDto {
	private String idDiag;
	private String idInt;
	private String idCtacte;
	private LocalDate fecha;
	private String idMedico;
	private String cie10;
	private String tipo;
	private String estado;
	private String obs;
	private String idPersonalUser;
	private String idEspecialidad;
	private String punto;
	
	
	public preinternamientoDiagnosticoDto() {}
	public preinternamientoDiagnosticoDto(String idDiag, String idInt, String idCtacte, LocalDate fecha, String idMedico, String cie10, String tipo, String estado, String obs, String idPersonalUser, String idEspecialidad, String punto) {
			this.idDiag = idDiag;
			this.idInt = idInt;
			this.idCtacte = idCtacte;
			this.fecha =fecha;
			this.idMedico = idMedico;
			this.cie10 = cie10;
			this.tipo = tipo;
			this.estado = estado;
			this.obs = obs;
			this.idPersonalUser = idPersonalUser; 
			this.idEspecialidad = idEspecialidad;
			this.punto = punto; 
					
	}
	
	//Getters y setters
	public String getIdDiag() {return idDiag; }
	public void setIdDiag(String idDiag) { this.idDiag = idDiag; }
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public LocalDate getFecha() {return fecha; }
	public void setFecha(LocalDate fecha) {this.fecha = fecha; }
	
	public String getIdMedico() {return idMedico; }
	public void setIdMedico(String idMedico) {this.idMedico = idMedico;  }
	
	public String getCie10() {return cie10; }
	public void setCie10(String cie10) {this.cie10 = cie10; }
	
	public String getTipo() {return tipo; }
	public void setTipo(String tipo) {this.tipo = tipo; }
	
	public String getEstado() {return estado; }
	public void setEstado(String estado) {this.estado = estado; }
	
    public String getObs() {return obs; }
    public void setObs(String obs) {this.obs = obs; }
    
    public String getIdPersonalUser() {return idPersonalUser; }
    public void setIdPersonalUser(String idPersonalUser) {this.idPersonalUser = idPersonalUser; }
	
    public String getIdEspecialidad() {return idEspecialidad; }
    public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad; }
    
    public String getPunto() {return punto; }
    public void setPunto(String punto) {this.punto = punto; }
    
}
