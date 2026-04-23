package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "idPersonal",
    "nroCtacte",
    "nombreCompleto",
    "nombre",
    "apePat",
    "apeMat",
    "idCtacte",
    "idInt"
})
public class ModoPacienteDto {
	private String idPersonal;
	private String nroCtacte;
	private String nombreCompleto;
	private String apepat;
	private String apemat;
	private String nombre;
	private String idCtacte;
	private String idInt;
	
	public ModoPacienteDto() {}
	public ModoPacienteDto(String idPersonal, String nroCtacte, String nombreCompleto, String apepat, String apemat, String nombre, String idCtacte, String idInt) {
		this.idPersonal = idPersonal;
		this.nroCtacte = nroCtacte;
		this.nombreCompleto = nombreCompleto;
		this.apepat = apepat;
		this.apemat = apemat;
		this.nombre = nombre;
		this.idCtacte = idCtacte;
		this.idInt = idInt;
	}
	
	//GETTERS AND SETTERS
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
	
	public String getNroCtacte() {return nroCtacte; }
	public void setNroCtacte(String nroCtacte) {this.nroCtacte = nroCtacte; }
	
	public String getNombreCompleto() {return nombreCompleto; }
	public void setNombreCompleto(String nombreCompleto) {this.nombreCompleto = nombreCompleto; }
	
	public String getApePat() {return apepat; }
	public void setApePat(String apepat) {this.apepat = apepat; }
	
	public String getApeMat() {return apemat; }
	public void setApeMat(String apemat) {this.apemat = apemat; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
	
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
}
