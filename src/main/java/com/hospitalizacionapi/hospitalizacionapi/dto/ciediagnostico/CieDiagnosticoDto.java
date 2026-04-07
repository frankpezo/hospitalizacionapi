package com.hospitalizacionapi.hospitalizacionapi.dto.ciediagnostico;

public class CieDiagnosticoDto {
	private String codigo;
	private String nombre;
	
	public CieDiagnosticoDto() {}
	public CieDiagnosticoDto(String codigo, String nombre) {
		this.codigo = codigo;
		this.nombre = nombre;
	}
	
	//Getters y setters
	public String getCodigo() {return codigo; }
	public void setCodigo(String codigo) {this.codigo = codigo; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
}
