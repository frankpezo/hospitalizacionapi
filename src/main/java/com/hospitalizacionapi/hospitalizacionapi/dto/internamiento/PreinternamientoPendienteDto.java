package com.hospitalizacionapi.hospitalizacionapi.dto.internamiento;

public class PreinternamientoPendienteDto {
	private String sucursal;
	private String idInt;
	private String ctacte;
	private String paciente;
	private String medico;
	private String especialidad;
	private String fechaPreIntCia;
	private String fechaOrd;
	private String login;
	
	
	public PreinternamientoPendienteDto() {}
	public PreinternamientoPendienteDto(String sucursal, String idInt, String ctacte, String paciente, String medico, String especialidad, String fechaPreIntCia, String fechaOrd, String login) {
			this.sucursal = sucursal;
			this.idInt= idInt;
			this.ctacte = ctacte;
			this.paciente = paciente;
			this.medico = medico;
			this.especialidad = especialidad;
			this.fechaPreIntCia = fechaPreIntCia;
			this.fechaOrd = fechaOrd;
			this.login = login;
	}
	
	//Getters and setters
	public String getSucursal() {return sucursal; }
	public void setSucursal(String sucursal) {this.sucursal = sucursal; }
	
	public String getIdInt() {return idInt; }
	public void setIdInt(String idInt) {this.idInt = idInt; }
	
	public String getCtacte() {return ctacte; }
	public void setCtacte(String ctacte) {this.ctacte = ctacte; }
	
	public String getPaciente() {return paciente; }
	public void setPaciente(String paciente) {this.paciente = paciente; }
	
	public String getMedico() {return medico; }
	public void setMedico(String medico) {this.medico = medico; }
	
	public String getEspecialidad() {return especialidad; }
	public void setEspecialidad(String especialidad) {this.especialidad = especialidad; }
	
	public String getFechaPreIntCia() {return fechaPreIntCia;  }
	public void setFechaPreIntCia(String fechaPreIntCia) {this.fechaPreIntCia=fechaPreIntCia; }
	
	public String getFechaOrd() {return fechaOrd; }
	public void setFechaOrd(String fechaOrd) {this.fechaOrd = fechaOrd; }

	public String getLogin() {return login; }
	public void setLogin(String login) {this.login = login; }
	
}