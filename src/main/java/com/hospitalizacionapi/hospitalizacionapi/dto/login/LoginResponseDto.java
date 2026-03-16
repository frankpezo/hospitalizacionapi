package com.hospitalizacionapi.hospitalizacionapi.dto.login;

public class LoginResponseDto {
	private String idPersonal;
	private String login;
	private String passwd;
	
	public LoginResponseDto() {}
	public LoginResponseDto(String idPersonal,String login, String passwd) {
		this.idPersonal = idPersonal;
		this.login = login;
		this.passwd = passwd;
	}
	
	//Getters and setters
	public String getIdPersonal() {return idPersonal; }
	public void setIdPersonal(String idPersonal) {this.idPersonal = idPersonal; }
	
	public String getLogin(){return login;}
	public void setLogin(String login) {this.login = login; }
	
	public String getPasswd() {return passwd; }
	public void setPasswd(String passwd) {this.passwd = passwd; }
}
