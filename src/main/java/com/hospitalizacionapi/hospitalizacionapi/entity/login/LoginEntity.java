package com.hospitalizacionapi.hospitalizacionapi.entity.login;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="datos_personales")
public class LoginEntity {
	@Id
	@Column(name="id_personal")
	private String idPersonal;
	
	@Column(name="login")
	private String login;
	
	@Column(name="passwd")
	private String passwd;
	
	public LoginEntity() {
	}
	
	public LoginEntity(String idPersonal, String login, String passwd) {
		this.idPersonal = idPersonal;
		this.login = login;
		this.passwd = passwd;
	}
	
	//Getter y setters
	public String getIdPersonal() {return idPersonal;}
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal;}
	
	public String getLogin() {return login; }
    public void setLogin(String login) {this.login = login; }	
    
    public String getPasswd() {return passwd; }
    public void setPasswd(String passwd) {this.passwd = passwd; }

}
