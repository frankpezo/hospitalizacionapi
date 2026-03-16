package com.hospitalizacionapi.hospitalizacionapi.dto.login;


public class LoginRequestDto {
	private String login;
	private String passwd;
	
	public LoginRequestDto() {}
	public LoginRequestDto(String login, String passwd) {
		this.login = login;
		this.passwd = passwd;
	}
	
	//Getters and setters
	public String getLogin(){return login;}
	public void setLogin(String login) {this.login = login; }
	
	public String getPasswd() {return passwd; }
	public void setPasswd(String passwd) {this.passwd = passwd; }
}
