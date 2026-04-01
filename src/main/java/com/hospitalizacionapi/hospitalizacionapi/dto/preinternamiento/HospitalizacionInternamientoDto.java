package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

import java.time.LocalDateTime;

public class HospitalizacionInternamientoDto {
	   private String idInt;
	   private String idCtacte;
	   private String idMedico;
	   private String idEspecialidad;
	   private String tipoInt; 
	   private String estado; 
	   private String idPersonalUser;
	   private String sucursal; 
	   private String paquete;
	   private LocalDateTime fechaPre;
	   private String userPre;
	   
	  
	   public HospitalizacionInternamientoDto() {}
	   public HospitalizacionInternamientoDto(
			   String idInt, String idCtacte, String idMedico, String idEspecialidad, String tipoInt, String estado, 
			   String idPersonalUser, String sucursal, String paquete, LocalDateTime fechaPre, String userPre) {
	   
		   		this.idInt = idInt;
		   		this.idCtacte = idCtacte;
		   		this.idMedico = idMedico;
		   		this.idEspecialidad =  idEspecialidad;
		   		this.tipoInt = tipoInt;
		   		this.estado = estado;
		   	    this.idPersonalUser = idPersonalUser;
		   	    this.sucursal = sucursal;
		   	    this.paquete = paquete;
		   	    this.fechaPre = fechaPre;
		   	    this.userPre = userPre;
		   		
	   }
	   
	   
	   //Getters and setters
	    public String getIdInt() {return idInt; }
	    public void setIdInt(String idInt) {this.idInt = idInt; }
	    
	    public String getIdCtacte() {return idCtacte; }
	    public void setIdCtacte(String idCtacte) { this.idCtacte = idCtacte; }
	    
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
	   
    
}
