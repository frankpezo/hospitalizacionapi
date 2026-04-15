package com.hospitalizacionapi.hospitalizacionapi.entity.patronservicio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PATRON")
public class PatronServicioEntity {
	@Id
	@Column(name="id_servicio")
	private String idServicio;
	
	@Column(name="nombre")
	private String nombre; 
	
	public PatronServicioEntity() {}
	public PatronServicioEntity(String idServicio, String nombre) {
			this.idServicio = idServicio; 
			this.nombre = nombre; 
	}
	
	//Getters and setters
	public String getIdServicio() {return idServicio; }
	public void setIdServicio(String idServicio) {this.idServicio = idServicio; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
	
}
