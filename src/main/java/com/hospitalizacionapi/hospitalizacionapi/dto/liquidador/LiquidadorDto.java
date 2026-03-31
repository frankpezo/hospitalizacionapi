package com.hospitalizacionapi.hospitalizacionapi.dto.liquidador;

public class LiquidadorDto {
	private String idPersonal;
	private String nombre; 
	
	public LiquidadorDto() {}
	public LiquidadorDto(String idPersonal, String nombre) { this.idPersonal = idPersonal; this.nombre = nombre; }
	
	//Getter y setters
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
}
