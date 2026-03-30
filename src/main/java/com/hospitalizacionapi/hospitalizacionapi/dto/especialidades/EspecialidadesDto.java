package com.hospitalizacionapi.hospitalizacionapi.dto.especialidades;

public class EspecialidadesDto {
	 private String idEspecialidad;
	 private String nombre;
	 
	 public EspecialidadesDto() {}
	 public EspecialidadesDto(String idEspecialidad, String nombre) {
		 	this.idEspecialidad = idEspecialidad;
		 	this.nombre = nombre;
	 }
	 
	 //getter and setters
	 public String getIdEspecialidad() {return idEspecialidad; }
	 public void setIdEspecialidad(String idEspecialidad ) {this.idEspecialidad = idEspecialidad; }
	 
	 public String getNombre() {return nombre; }
	 public void setNombre(String nombre) {this.nombre = nombre; }
	 
}
