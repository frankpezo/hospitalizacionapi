package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.busqueda;

public class ModoCuentaDto {
	private String idCtacte;
	private String idInt;
	private String nroCuenta;
	
	
	public ModoCuentaDto() {}
	public ModoCuentaDto(String idCtacte, String idInt, String nroCuenta) {
			this.idCtacte = idCtacte;
			this.idInt = idInt;
			this.nroCuenta = nroCuenta;
	}

	
	//Getters and setters
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	public String getNroCuenta() {return nroCuenta; }
	public void setNroCuenta(String nroCuenta) {this.nroCuenta = nroCuenta; }

}
