package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class PreinternamientoDetalleResponse {
    private String idInt;
    private String idCtacte;
    private String idMedico;
    private String idEspecialidad;
    private String tipoInt;
    private String sucursal;
    private String paquete;
    private String medico;
    private String especialidad;
    private String fechaPre;
    private String responsableNombre;
    private String responsableDirec;
    private String responsableFono;
    //SEGUNDO FORMULARIO
    private String nroHab;
	   private String tipoHab;
	 
	 
	 public PreinternamientoDetalleResponse() {}
	 public PreinternamientoDetalleResponse(String idInt, String idCtacte, String idMedico, String idEspecialidad, String tipoInt, String sucursal, String paquete ,String medico, String especialidad, String fechaPre, String responsableNombre, String responsableDirec, String responsableFono) {
		 	 this.idInt = idInt;
		 	 this.idCtacte = idCtacte;
		 	 this.idMedico = idMedico;
		 	 this.idEspecialidad = idEspecialidad;
		 	 this.tipoInt = tipoInt;
		 	 this.sucursal = sucursal;
		 	 this.paquete = paquete; 
		 	 this.medico = medico;
		 	 this.especialidad = especialidad;
		 	 this.fechaPre = fechaPre; 
		 	 this.responsableNombre = responsableNombre;
		 	 this.responsableDirec = responsableDirec;
		 	 this.responsableFono = responsableFono; 
	 }
	 
	 //Getters y setters
	 public String getIdInt() {return idInt; }
	 public void setIdInt(String idInt) {this.idInt = idInt; }
	 
	 public String getIdCtacte() {return idCtacte; }
	 public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	 
	 public String getIdMedico(){return idMedico; }
	 public void setIdMedico(String idMedico) {this.idMedico = idMedico; }
	 
	 public String getIdEspecialidad() {return idEspecialidad; }
	 public void setIdEspecialidad(String idEspecialidad) {this.idEspecialidad = idEspecialidad;}
	 
	 public String getTipoInt() {return tipoInt; }
	 public void setTipoInt(String tipoInt) {this.tipoInt = tipoInt; }
	 
	 public String getSucursal() {return sucursal; }
	 public void setSucursal(String sucursal) {this.sucursal = sucursal; }
	 
	 public String getPaquete() {return paquete; }
	 public void setPaquete(String paquete) {this.paquete = paquete; }
	 
	 public String getMedico() {return medico;}
	 public void setMedico(String medico) {this.medico = medico; }
	 
	 public String getEspecialidad() {return especialidad; }
	 public void setEspecialidad(String especialidad){this.especialidad = especialidad; }
	 
	 public String getFechaPre() {return fechaPre; }
	 public void setFechaPre(String fechaPre) {this.fechaPre = fechaPre; }
	 
	 public String getResponsableNombre() {return responsableNombre; }
	 public void setResponsableNombre(String responsableNombre) {this.responsableNombre = responsableNombre; }
	 
	 public String getResponsableDirec() {return responsableDirec; }
	 public void setResponsableDirec(String responsableDirec) {this.responsableDirec = responsableDirec; }
	 
	 public String getResponsableFono() {return responsableFono; }
	 public void setResponsableFono(String responsableFono) {this.responsableFono = responsableFono; }
	 //Formulario internamiento previo
	    public String getNroHab() {return nroHab; }
	    public void setNroHab(String nroHab) {this.nroHab = nroHab; }
	    
	    public String getTipoHab() {return tipoHab; }
	    public void setTipoHab(String tipoHab) {this.tipoHab = tipoHab; }
	 
	 

}
