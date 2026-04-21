package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento;

public class FinalizarInternamientoRequest {
	private String idInt;
	private String idCtacte;
	
	public FinalizarInternamientoRequest() {}
	public FinalizarInternamientoRequest(String idInt, String idCtacte) {
		this.idInt = idInt;
		this.idCtacte = idCtacte;
	}
	
	//Getters and Setters
		public String getIdInt() {return idInt; }
		public void setIdInt(String idInt) {this.idInt = idInt; }
		
		public String getIdCtacte() {return idCtacte; }
		public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
}
