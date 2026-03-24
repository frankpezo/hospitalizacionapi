package com.hospitalizacionapi.hospitalizacionapi.dto.activarhop;

public class CuentaInternamientoDto {
	private String idInt;
	private String idCtacte;
	private String nroCtacte;
	private String plan;
	private String atencion;
	private String consumo;
	private String compania;
	private String empresa;
	

	public CuentaInternamientoDto(String idInt, String idCtacte, String nroCtacte, String plan, String atencion, String consumo, String compania, String empresa) {
		this.idInt = idInt;
		this.idCtacte = idCtacte;
		this.nroCtacte = nroCtacte;
		this.plan = plan;
		this.atencion = atencion;
		this.consumo = consumo;
		this.compania = compania;
		this.empresa = empresa;
	}
	
	//Getter and Setters
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) { this.idInt = idInt; }
	
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) { this.idCtacte =  idCtacte; }
	
	public String getNroCtacte() {return nroCtacte; }
	public void setNroCtacte(String nroCtacte) {this.nroCtacte = nroCtacte; }
	
	public String getPlan() {return plan; }
	public void setPlan(String plan) {this.plan = plan; }
	
	public String getAtencion() {return atencion; }
	public void setAtencion(String atencion) {this.atencion = atencion; }
	
	public String getConsumo() {return consumo; }
	public void setConsumo(String consumo) {this.consumo = consumo; }
	
	public String getCompania() {return compania; }
	public void setCompania(String compania) {this.compania = compania; }
	
	public String getEmpresa() {return empresa; }
	public void setEmpresa(String empresa) {this.empresa = empresa; }
	
	
}










