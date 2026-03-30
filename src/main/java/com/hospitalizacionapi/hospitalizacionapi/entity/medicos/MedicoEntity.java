package com.hospitalizacionapi.hospitalizacionapi.entity.medicos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="DATOS_MEDICO")
public class MedicoEntity {
		@Id
		@Column(name="id_personal")
		private String idPersonal; 
		
		@Column(name="codigo")
		private String codigo; 
		
		
		public MedicoEntity() {}
		public MedicoEntity(String idPersonal, String codigo) {
			this.idPersonal = idPersonal;
			this.codigo = codigo;
		}
		
		
		//Gettes y setters
		public String getIdPersonal() {return idPersonal; }
		public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
		
		public String getCodigo() {return codigo; }
		public void setCodigo(String codigo) {this.codigo = codigo; }
}
