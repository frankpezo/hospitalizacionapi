package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento.edicion;

public class ShowInternamientoIdIntDto {
	private String idCtacte;
	private String idInt;
	private String idEspecialidad;
	private String especialidad;
	private String idMedico;
	private String medico;
	private String tipoInt;
	private String paquete;
	private String sucursal;
	private String nroHab;
	private String tipoHab;
	private String cama;
		
	
	public ShowInternamientoIdIntDto() {}
	public ShowInternamientoIdIntDto(String idCtacte, String idInt, String idEspecialidad, String especialidad, String idMedico, String medico, String tipoInt, 
									String paquete, String sucursal, String nroHab, String tipoHab, String cama) {
				
									this.idCtacte = idCtacte;
									this.idInt = idInt;
									this.idEspecialidad = idEspecialidad;
									this.especialidad = especialidad;
									this.idMedico = idMedico;
									this.medico = medico;
									this.tipoInt = tipoInt;
									this.paquete = paquete;
									this.sucursal = sucursal;
									this.nroHab = nroHab;
									this.tipoHab = tipoHab;
									this.cama = cama; 
										
		        
	}
	
	
	
	//GETTERS AND SETTERS
	public String getIdCtacte() {return idCtacte; }
	public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	public String getIdEspecialidad() {return idEspecialidad; }
	public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad; }
	
	public String getEspecialidad() {return especialidad; }
	public void setEspecialidad(String especialidad) {this.especialidad = especialidad; }
	
	public String getIdMedico() {return idMedico; }
	public void setIdMedico(String idMedico) {this.idMedico = idMedico; }
	
	public String getMedico() {return medico; }
	public void setMedico(String medico) {this.medico = medico; }
	
	public String getTipoInt() {return tipoInt; }
	public void setTipoInt(String tipoInt) {this.tipoInt = tipoInt; }
	
	public String getPaquete() {return paquete; }
	public void setPaquete(String paquete) {this.paquete = paquete; }
	
	public String getSucursal() {return sucursal; }
	public void setSucursal(String sucursal) {this.sucursal = sucursal; }
	
	public String getNroHab() {return nroHab; }
	public void setNroHab(String nroHab) {this.nroHab = nroHab; }
	
	public String getTipoHab() {return tipoHab; }
	public void setTipoHab(String tipoHab) {this.tipoHab = tipoHab; }
	
    public String getCama() {return cama; }
    public void setCama(String cama) {this.cama = cama; }
	

}
