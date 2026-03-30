package com.hospitalizacionapi.hospitalizacionapi.entity.especialidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ADM_ESPECIALIDADES")
public class EspecialidadesEntity {
	@Id
	@Column(name="id_especialidad")
	private String idEspecialidad; 
	
	@Column(name="nombre")
	private String nombre; 
	
	
	public EspecialidadesEntity() {}
	public EspecialidadesEntity(String idEspecialidad, String nombre) {
		this.idEspecialidad = idEspecialidad;
		this.nombre = nombre; 
	}
	
	//GETTERS Y SETTERS
	public String getIdEspecialidad() {return idEspecialidad; }
	public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
}
