package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class PreinternamientoDetalleRequest {
	private String idInt;

	
	public PreinternamientoDetalleRequest() {}
	public PreinternamientoDetalleRequest(String idInt){
			this.idInt = idInt;
	}
	
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	
	
}
