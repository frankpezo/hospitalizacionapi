package com.hospitalizacionapi.hospitalizacionapi.dto.patronservicio;

public class PatronServicioDto {
	private String idServicio;
	private String nombre;
	
	public PatronServicioDto() {}
	public PatronServicioDto(String idServicio, String nombre) {
		this.idServicio = idServicio;
		this.nombre = nombre;
	}
	
	//Getters and setters
	public String getIdServicio() {return idServicio; }
	public void setIdServicio(String idServicio) {this.idServicio = idServicio; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
}
