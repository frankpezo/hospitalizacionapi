package com.hospitalizacionapi.hospitalizacionapi.dto.login;

public class LoginResponseDto {
	private String idPersonal;
	private String login;

	public LoginResponseDto() {
	}

	public LoginResponseDto(String idPersonal, String login) {
		this.idPersonal = idPersonal;
		this.login = login;
	}

	// Getters and setters
	public String getIdPersonal() {
		return idPersonal;
	}

	public void setIdPersonal(String idPersonal) {
		this.idPersonal = idPersonal;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}
}
