package com.hospitalizacionapi.hospitalizacionapi.dto.preinternamiento;

public class PreinternamientoDetalleResponse {
	 private String idInt;
	 private String idCtacte;
	 private String idMedico;
	 private String medico;
	 private String especialidad;
	 private String fechaPre;
	 
	 public PreinternamientoDetalleResponse() {}
	 public PreinternamientoDetalleResponse(String idInt, String idCtacte, String idMedico, String medico, String especialidad, String fechaPre) {
		 	 this.idInt = idInt;
		 	 this.idCtacte = idCtacte;
		 	 this.idMedico = idMedico;
		 	 this.medico = medico;
		 	 this.especialidad = especialidad;
		 	 this.fechaPre = fechaPre; 
	 }
	 
	 //Getters y setters
	 public String getIdInt() {return idInt; }
	 public void setIdInt(String idInt) {this.idInt = idInt; }
	 
	 public String getIdCtacte() {return idCtacte; }
	 public void setIdCtacte(String idCtacte) {this.idCtacte = idCtacte; }
	 
	 public String getIdMedico(){return idMedico; }
	 public void setIdMedico(String idMedico) {this.idMedico = idMedico; }
	 
	 public String getMedico() {return medico;}
	 public void setMedico(String medico) {this.medico = medico; }
	 
	 public String getEspecialidad() {return especialidad; }
	 public void setEspecialidad(String especialidad){this.especialidad = especialidad; }
	 
	 public String getFechaPre() {return fechaPre; }
	 public void setFechaPre(String fechaPre) {this.fechaPre = fechaPre; }
	 
	 

}
