package com.hospitalizacionapi.hospitalizacionapi.entity.preinternamientodiagnostico;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PAC_DIAG")
public class PreinternamientoDiagnosticoEntity {
	@Id
	@Column(name="id_diag")
	private String idDiag;
	
	@Column(name="id_int")
	private String idInt;
	
	@Column(name="id_ctacte")
	private String idCtacte;
	
	@Column(name="fecha")
	private LocalDate fecha;
	
	@Column(name="id_medico")
	private String idMedico;
	
	@Column(name="cie10")
	private String cie10; 
	
	@Column(name="tipo")
	private String tipo;
	
	@Column(name="estado")
	private String estado; 
	
	@Column(name="obs")
	private String obs;
	
	@Column(name="id_personal_user")
	private String idPersonalUser; 
	
	@Column(name="id_especialidad")
	private String idEspecialidad; 
	
	@Column(name="punto")
	private String punto; 
	
	
	public PreinternamientoDiagnosticoEntity() {}
	public PreinternamientoDiagnosticoEntity(String idDiag, String idInt, String idCtacte, LocalDate fecha, String idMedico, String cie10, String tipo, String estado, String obs, String idPersonalUser, String idEspecialidad, String punto) {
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
