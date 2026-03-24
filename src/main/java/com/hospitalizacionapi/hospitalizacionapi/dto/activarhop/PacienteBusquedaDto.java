package com.hospitalizacionapi.hospitalizacionapi.dto.activarhop;


public class PacienteBusquedaDto {
  private String idPersonal;
  private String nombreCompleto;
  private String dni;
  private String nroCuenta;
  
  public PacienteBusquedaDto() {}
  
  public PacienteBusquedaDto(String idPersonal, String nombreCompleto, String dni, String nroCuenta) {
	   this.idPersonal = idPersonal;
	   this.nombreCompleto = nombreCompleto;
	   this.dni = dni;
	   this.nroCuenta = nroCuenta;
  }
  
  
  //Getter y Setters
  public String getIdPersonal() { return idPersonal; }
  public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; } 
  
  public String getNombreCompleto() {return nombreCompleto; }
  public void setNombreCompleto(String nombreCompleto) {this.nombreCompleto = nombreCompleto; }
  
  public String getDni() {return dni; }
  public void setDni(String dni) { this.dni = dni; }
  
  public String getNroCuenta() {return nroCuenta; }
  public void setNroCuenta(String nroCuenta) {this.nroCuenta = nroCuenta; }
  
}
