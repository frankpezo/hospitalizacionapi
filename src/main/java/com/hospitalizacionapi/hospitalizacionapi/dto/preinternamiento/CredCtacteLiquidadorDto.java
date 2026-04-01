package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class CredCtacteLiquidadorDto {
	private String idCtacte;
	private String titular;
	private String paquete;
	private String idLiqUser;
	
	public CredCtacteLiquidadorDto() {}
	public CredCtacteLiquidadorDto(String idCtacte, String titular, String paquete, String idLiqUser) {
		 this.idCtacte = idCtacte;
		 this.titular = titular;
		 this.paquete = paquete;
		 this.idLiqUser = idLiqUser;
	}
	
	//GETTERS Y SETTERS
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public String getTitular() {return titular; }
	public void setTitular(String titular) {this.titular = titular; }
	
	public String getPaquete() {return paquete; }
	public void getPaquete(String paquete) {this.paquete = paquete; }
	
	public String getIdLiqUser() {return idLiqUser; }
	public void getIdLiqUser(String idLiqUser) {this.idLiqUser = idLiqUser; }
	
}
