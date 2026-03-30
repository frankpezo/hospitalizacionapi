package com.hospitalizacionapi.hospitalizacionapi.dto.medicos;

public class MedicoDto {
	private String idPersonal;
	private String nombre; 
	private String codigo;
	private String esp;

	public MedicoDto() {}
	public MedicoDto(String idPersonal, String nombre, String codigo, String esp) {
		this.idPersonal = idPersonal;
		this.nombre = nombre;
		this.codigo = codigo; 
		this.esp = esp;
	}
	
	//Getter y setters
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal){this.idPersonal = idPersonal; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
	
	public String getCodigo() {return codigo; }
	public void setCodigo(String codigo) {this.codigo = codigo; }
	
	public String getEsp() {return esp; }
	public void setEsp(String esp) {this.esp = esp; }
}
