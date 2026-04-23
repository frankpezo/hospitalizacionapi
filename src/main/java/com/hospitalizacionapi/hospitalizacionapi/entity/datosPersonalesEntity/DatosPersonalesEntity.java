package com.hospitalizacionapi.hospitalizacionapi.entity.datosPersonalesEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="DATOS_PERSONALES")
public class DatosPersonalesEntity {
	@Id
	@Column(name="id_personal")
	private String idPersonal;
	
	@Column(name="nombre")
	private String nombre;

	@Column(name="apepat")
	private String apepat;
	
	@Column(name="apemat")
	private String apemat; 
	
	public DatosPersonalesEntity() {}
	public DatosPersonalesEntity(String idPersonal,String nombre, String apepat, String apemat) {
		this.nombre = nombre;
		this.apepat = apepat;
		this.apemat = apemat;
	}
	
	//getters and setters
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
	
	public String getNombre() {return nombre; }
	public void setNombre(String nombre) {this.nombre = nombre; }
	
	public String getApePat() {return apepat; }
	public void setApePat(String apepat) {this.apepat = apepat; }
	
	public String getApeMat() {return apemat; }
	public void setApeMat(String apemat) {this.apemat = apemat; }
	
	
	

}
