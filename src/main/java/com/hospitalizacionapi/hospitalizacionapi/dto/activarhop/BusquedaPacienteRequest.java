package com.hospitalizacionapi.hospitalizacionapi.dto.activarhop;

public class BusquedaPacienteRequest {
	private String modo;
	private String dni;
	private String apepat;
	private String apemat;
	private String nombres;
	private String nroCuenta;
	
	
	public BusquedaPacienteRequest() {}
	/*public BusquedaPacienteRequest(String modo, String dni, String apepat, String apemat, String nombres, String nroCuenta) {
		   this.modo = modo;
		   this.dni = dni;
		   this.apepat = apepat;
		   this.apemat = apemat;
		   this.nombres = nombres;
		   this.nroCuenta = nroCuenta;
	}*/
	
	//Setter y getters
	public String getModo() {return modo; }
	public void setModo(String modo){this.modo = modo; }
	
	public String getDni() {return dni; }
	public void setDni(String dni) {this.dni = dni; }
	
	public String getApepat() {return apepat; }
	public void setApepat(String apepat) {this.apepat = apepat; }
	
	public String getApemat() {return apemat; }
	public void setApemat(String apemat) { this.apemat = apemat; }
	
	public String getNombres() {return nombres; }
	public void setNombres(String nombres) {this.nombres = nombres; }
	
	public String getNroCuenta() {return nroCuenta; }
	public void setNroCuenta(String nroCuenta) {this.nroCuenta = nroCuenta; }
}
