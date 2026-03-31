package com.hospitalizacionapi.hospitalizacionapi.entity.liquidador;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="LIQUIDADOR")
public class LiquidadorEntity {
	@Id
	@Column(name="id_personal")
	private String idPersonal; 
	
	public LiquidadorEntity() {}
	public LiquidadorEntity(String idPersonal) {this.idPersonal = idPersonal; }
	
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
}
