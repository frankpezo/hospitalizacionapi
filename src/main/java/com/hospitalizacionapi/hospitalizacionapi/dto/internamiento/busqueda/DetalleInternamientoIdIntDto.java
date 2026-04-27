package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public class DetalleInternamientoIdIntDto {
	private String idCtacte;
	private String idMedico;
	private String medico;
	@JsonFormat(pattern = "dd/MM/yyyy")
	private LocalDate fecha;
	private String tipoInt;
	private String nroHab;
	private LocalTime hora;
	private String tipoHab; 
	private String cama;
	
	public DetalleInternamientoIdIntDto() {}
	public DetalleInternamientoIdIntDto(String idCtacte, String idMedico, String medico, LocalDate fecha, String tipoInt, String nroHab, LocalTime hora, String tipoHab, String cama) {
			this.idCtacte = idCtacte;
			this.idMedico = idMedico;
			this.medico = medico;
			this.fecha = fecha;
			this.tipoInt = tipoInt;
			this.nroHab = nroHab;
			this.hora = hora;
			this.tipoHab = tipoHab;
			this.cama = cama; 
	}
	
	
	//Getters y setters
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public String getIdMedico() {return idMedico; }
	public void setIdMedico(String idMedico) {this.idMedico = idMedico; }
	
	public String getMedico() {return medico; }
	public void setMedico(String medico) {this.medico = medico; }	
	
	public LocalDate getFecha() {return fecha; }
	public void setFecha(LocalDate fecha) {this.fecha = fecha; }
	
	public String getTipoInt() {return tipoInt; }
	public void setTipoInt(String tipoInt) {this.tipoInt = tipoInt;}
	
	public String getNroHab() {return nroHab; }
	public void setNroHab(String nroHab) {this.nroHab = nroHab; }
	
	public LocalTime getHora() {return hora; }
	public void setHora(LocalTime hora) {this.hora = hora; }
	
	public String getTipoHab() {return tipoHab; }
	public void setTipoHab(String tipoHab) {this.tipoHab = tipoHab; }
	
	public String getCama() {return cama; }
	public void setCama(String cama) {this.cama = cama; }

}
