package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.edicion;

public class UpdateInternamientoIdIntDto {
	private String idInt;
	private String idCtacte;
	//Hosp int
	private String idEspecialidad;
	private String idMedico;
	private String tipoInt;
	private String sucursal;
	private String nroHab;
	private String tipoHab;
	//hosp int hab
	private String cama; 
	//cred_ctacte
	private String paquete; 

   public UpdateInternamientoIdIntDto() {}
   public UpdateInternamientoIdIntDto(String idInt, String idCtacte, String idEspecialidad, String idMedico, String tipoInt, String sucursal, String nroHab, String tipoHab, 
		   							  String cama, String paquete
) {
	   this.idInt = idInt;
	   this.idCtacte = idCtacte; 
	   this.idEspecialidad = idEspecialidad;
	   this.idMedico = idMedico;
	   this.tipoInt = tipoInt;
	   this.sucursal = sucursal;
	   this.nroHab = nroHab;
	   this.tipoHab = tipoHab;
	   this.cama = cama;
	   this.paquete = paquete;
	   
	   
   }
 
   
   //Getters and Setters
   public String getIdInt(){return idInt; }
   public void setIdInt(String idInt) {this.idInt = idInt; }
   
   public String getIdCtacte(){return idCtacte; }
   public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
   
   public String getIdEspecialidad() {return idEspecialidad; }
   public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad; }
   
   public String getIdMedico() {return idMedico; }
   public void setIdMedico(String idMedico) {this.idMedico = idMedico; }

   public String getTipoInt() {return tipoInt; }
   public void setTipoInt(String tipoInt) {this.tipoInt = tipoInt; }
   
   public String getSucursal() {return sucursal; }
   public void setSucursal(String sucursal) {this.sucursal = sucursal; }
   
   public String getNroHab() {return nroHab; }
   public void setNroHab(String nroHab) {this.nroHab = nroHab; }
   
   public String getTipoHab() {return tipoHab; }
   public void setTipoHab(String tipoHab) {this.tipoHab = tipoHab; }
   
   public String getCama() {return cama; }
   public void setCama(String cama) {this.cama = cama; }
   
   public String getPaquete() {return paquete; }
   public void setPaquete(String paquete) {this.paquete = paquete; }
   
}
