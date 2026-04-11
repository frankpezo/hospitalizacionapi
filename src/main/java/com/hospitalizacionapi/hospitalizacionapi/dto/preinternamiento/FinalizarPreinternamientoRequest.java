package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class FinalizarPreinternamientoRequest {
	private String idInt;
	private String idCtacte;
	
	public FinalizarPreinternamientoRequest() {}
	public FinalizarPreinternamientoRequest(String idInt, String idCtacte) {
		this.idInt = idInt;
		this.idCtacte = idCtacte;
	}
	
	//Getters and Setters
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
}
