package com.hospitalizacionapi.hospitalizacionapi.entity.HospitalizacionInternoResponsable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="HOSP_INT_RESP")
public class HospitalizacionInternoResponsable {
  @Id
  @Column(name="id_resp")
  private String idResp;
  
  @Column(name="id_int")
  private String idInt;
  
  @Column(name="nombre")
  private String nombre; 
  
  @Column(name="direc")
  private String direc; 
  
  @Column(name="fono")
  private String fono;
  
  
  public HospitalizacionInternoResponsable() {}
  public HospitalizacionInternoResponsable(String idResp, String idInt, String nombre, String direc, String fono) {
	  	this.idResp = idResp;
	  	this.idInt = idInt;
	  	this.nombre = nombre;
	  	this.direc = direc;
	  	this.fono = fono;
  }
  
  
  //Getters y Setters
  public String getIdResp() {return idResp; }
  public void setIdResp(String idResp) {this.idResp = idResp; }
  
  public String getIdInt() {return idInt; }
  public void setIdInt(String idInt) {this.idInt = idInt; }
  
  public String getNombre() {return nombre; }
  public void setNombre(String nombre) {this.nombre = nombre; }
  
  public String getDirec() {return direc; }
  public void setDirec(String direc) {this.direc = direc; }
  
  public String getFono() {return fono; }
  public void setFono(String fono) {this.fono = fono; }
  
}
