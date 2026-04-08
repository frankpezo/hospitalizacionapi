package com.hospitalizacionapi.hospitalizacionapi.entity.ciediagnostico;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="CIE10")
public class CieDiagnosticoEntity {
	@Id
	@Column(name="codigo")
	private String codigo; 
	
	@Column(name="nombre")
	private String nombre;
	
	public CieDiagnosticoEntity() {}
	public CieDiagnosticoEntity(String codigo, String nombre) {
		this.codigo = codigo;
		this.nombre = nombre;
	}
	
	//Getters and setters
	public String getCodigo() {return codigo; }
	public void setCodigo(String codigo) {this.codigo = codigo; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
}
