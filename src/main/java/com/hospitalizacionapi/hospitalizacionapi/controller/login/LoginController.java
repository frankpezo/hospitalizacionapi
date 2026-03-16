package com.hospitalizacionapi.hospitalizacionapi.controller.login;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginResponseDto;
import org.springframework.beans.factory.annotation.Autowired;

import com.hospitalizacionapi.hospitalizacionapi.service.login.LoginService;

@RestController
@RequestMapping("/api/auth")
public class LoginController {
	@Autowired
	private LoginService loginService;

	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto request) {
		LoginResponseDto response = loginService.login(request);

		return ResponseEntity.ok(response);
	}
}
