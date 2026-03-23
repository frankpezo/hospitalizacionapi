package com.hospitalizacionapi.hospitalizacionapi.dto.login;

import java.util.List;

public class AuthMeResponseDto {
	private String idPersonal;
	private String login;
	private String idArea;
	private List<Integer> accessIds;
	
	public AuthMeResponseDto() {
		
	}
	
	public AuthMeResponseDto(String idPersonal, String login, String idArea, List<Integer> accessIds) {
		this.idPersonal = idPersonal;
		this.login = login;
		this.idArea = idArea;
		this.accessIds = accessIds;
	}
	
	//Getter and setters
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
	
	public String getIdArea() {
		return idArea;
	}
	
	public void setIdArea(String idArea) {
		this.idArea = idArea;
	}
	
	public List<Integer> getAccessIds(){
		return accessIds;
	}
	
	public void setAccessIds(List<Integer> accessIds) {
		this.accessIds = accessIds;
	}


	
}




















