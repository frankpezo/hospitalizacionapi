package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class HospitalizacionInternoResponsableDto {
	 private String idResp;
	 private String idInt;
	 private String nombre;
	 private String direc;
	 private String fono; 
	 
	 public HospitalizacionInternoResponsableDto() {}
	 public HospitalizacionInternoResponsableDto(String idResp, String idInt, String nombre, String direc, String fono) {
		 	this.idResp = idResp;
		 	this.idInt = idInt;
		 	this.nombre = nombre;
		 	this.direc = direc;
		 	this.fono = fono;
	 }
	 
	 //Getters y setters
	  public String getIdResp() {return idResp; }
	  public void setIdResp(String idResp) {this.idResp = idResp; }
	  
	  public String getIdInt() {return idInt; }
	  public void setIdInt(String idInt) {this.idInt = idInt;  }
	  
	  public String getNombre() {return nombre; }
	  public void setNombre(String nombre) {this.nombre = nombre; }
	  
	  public String getDirec() {return direc; }
	  public void setDirec(String direc) {this.direc = direc; }
	  
	  public String getFono() {return fono; }
	  public void setFono(String fono) {this.fono =fono; }
}
