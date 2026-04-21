package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento;

public class DetalleInternamientoDto {
	private String fechaDiagnostico;
	private String cama;
	private String nroHabtiacion;
	private String tipoHabitacion;
	
	public DetalleInternamientoDto(){}
	public DetalleInternamientoDto(String fechaDiagnostico, String cama, String nroHabitacion, String tipoHabitacion){
		this.fechaDiagnostico = fechaDiagnostico;
		this.cama = cama;
		this.nroHabtiacion = nroHabitacion;
		this.tipoHabitacion = tipoHabitacion;
	}
	
	
	//Getter y Setters
	public String getFechaDiagnostico() {return fechaDiagnostico; }
	public void setFechaDiagnostico(String fechaDiagnostico) {this.fechaDiagnostico = fechaDiagnostico;  }
	
	public String getCama() {return cama; }
	public void setCama(String cama) {this.cama = cama; }
	
	public String getNroHabitacion() {return nroHabtiacion; }
	public void setNroHabitacion(String nroHabitacion) {this.nroHabtiacion = nroHabitacion; }
	
	public String getTipoHabitacion() {return tipoHabitacion; }
	public void setTipoHabitacion(String tipoHabitacion) {this.tipoHabitacion =  tipoHabitacion; }
	
	
}
