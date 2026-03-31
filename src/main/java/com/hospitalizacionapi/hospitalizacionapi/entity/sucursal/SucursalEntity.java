package com.hospitalizacionapi.hospitalizacionapi.entity.sucursal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="SUCURS")
public class SucursalEntity {
	@Id
	@Column(name="numero")
	private String numero; 
	
	@Column(name="nombre")
	private String nombre; 
	
	
	public SucursalEntity() {}
	public SucursalEntity(String numero, String nombre) {
		this.numero = numero;
		this.nombre = nombre;
	}
	
	
	//Getters y Setters
	public String getNumero() {return numero; }
	public void setNumero(String numero) {this.numero = numero; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
	
}
