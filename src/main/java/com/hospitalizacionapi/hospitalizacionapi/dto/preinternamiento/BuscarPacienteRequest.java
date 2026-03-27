package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class BuscarPacienteRequest {
	public String modo; //Paciente o cuenta
	public String apepat;
	public String apemat;
	public String nombres;
	public String numeroCuenta;
	
	//Getter y setters
	 public String getModo() {return modo; }
	 public void setModo(String modo) {this.modo = modo; }

	 public String getApepat() {return apepat; }
	 public void setApepat(String apepat) {this.apepat = apepat; }
	 
	 public String getApemat() {return apemat;}
	 public void setApemat(String apemat) {this.apemat = apemat; }
	 
	 public String getNombres() {return nombres; }
	 public void setNombres(String nombres) {this.nombres = nombres; }
	 
	 public String getNumeroCuenta() {return numeroCuenta; }
	 public void setNumeroCuenta(String numeroCuenta) {this.numeroCuenta = numeroCuenta; }
}
