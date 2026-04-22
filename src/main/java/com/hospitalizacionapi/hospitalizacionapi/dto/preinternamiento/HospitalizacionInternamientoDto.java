package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class HospitalizacionInternamientoDto {
	   private String idInt;
	   private String idCtacte;
	   private LocalDate fecha; 
	   private LocalTime hora; 
	   private String idMedico;
	   private String idEspecialidad;
	   private String tipoInt; 
	   private String estado; 
	   private String idPersonalUser;
	   private String sucursal; 
	   private String paquete;
	   private LocalDateTime fechaPre;
	   private String userPre;
	   //Para formulario preinternamiento
	   private String nroHab;
	   private String tipoHab;


	   
	  
	   public HospitalizacionInternamientoDto() {}
	   public HospitalizacionInternamientoDto(
			   String idInt, String idCtacte, LocalDate fecha, LocalTime hora,  String idMedico, String idEspecialidad, String tipoInt, String estado, 
			   String idPersonalUser, String sucursal, String paquete, LocalDateTime fechaPre, String userPre, String nroHab, String tipoHab) {
	   
		   		this.idInt = idInt;
		   		this.idCtacte = idCtacte;
		   		this.fecha = fecha;
    			this.hora = hora; 
		   		this.idMedico = idMedico;
		   		this.idEspecialidad =  idEspecialidad;
		   		this.tipoInt = tipoInt;
		   		this.estado = estado;
		   	    this.idPersonalUser = idPersonalUser;
		   	    this.sucursal = sucursal;
		   	    this.paquete = paquete;
		   	    this.fechaPre = fechaPre;
		   	    this.userPre = userPre;
		   	    //
		   	    this.nroHab = nroHab;
		   	    this.tipoHab = tipoHab;
		   		
	   }
	   
	   
	   //Getters and setters
	    public String getIdInt() {return idInt; }
	    public void setIdInt(String idInt) {this.idInt = idInt; }
	    
	    public String getIdCtacte() {return idCtacte; }
	    public void setIdCtacte(String idCtacte) { this.idCtacte = idCtacte; }
	    
	    public LocalDate getFecha() {return fecha; }
	    public void setFecha(LocalDate fecha) {this.fecha = fecha; }
	    
	    public LocalTime getHora() {return hora; }
	    public void setHora(LocalTime hora) {this.hora = hora; }
	    
	    public String getIdMedico() {return idMedico; }
	    public void setIdMedico(String idMedico) {this.idMedico = idMedico; }
	    
	    public String getIdEspecialidad() {return idEspecialidad; }
	    public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad; }
	    
	    public String getTipoInt() {return tipoInt; }
	    public void setTipoInt(String tipoInt) {this.tipoInt = tipoInt; }

	    public String getEstado() {return estado; }
	    public void setEstado(String estado) {this.estado = estado; }
	    
	    public String getIdPersonalUser() {return idPersonalUser; }
	    public void setIdPersonalUser(String idPersonalUser) {this.idPersonalUser = idPersonalUser;}
	    
	    public String getSucursal() {return sucursal; }
	    public void setSucursal(String sucursal) {this.sucursal = sucursal; }
	    
	    public String getPaquete() {return paquete; }
	    public void setPaquete(String paquete) {this.paquete = paquete; }
	    
	    public LocalDateTime getFechaPre() {return fechaPre; }
	    public void setFechaPre(LocalDateTime fechaPre) {this.fechaPre = fechaPre; }
	    
	    public String getUserPre() {return userPre; }
	    public void setUserPre(String userPre) {this.userPre = userPre;}
	    
	    //Formulario internamiento previo
	    public String getNroHab() {return nroHab; }
	    public void setNroHab(String nroHab) {this.nroHab = nroHab; }
	    
	    public String getTipoHab() {return tipoHab; }
	    public void setTipoHab(String tipoHab) {this.tipoHab = tipoHab; }
	
    
}
