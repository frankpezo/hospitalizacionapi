package com.hospitalizacionapi.hospitalizacionapi.controller.login;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.common.ApiResponse;
import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginResponseDto;
import org.springframework.beans.factory.annotation.Autowired;

import com.hospitalizacionapi.hospitalizacionapi.service.login.LoginService;

@RestController
@RequestMapping("/api")
// @CrossOrigin(origins = "http://localhost:5173")
public class LoginController {
	@Autowired
	private LoginService loginService;

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<LoginResponseDto>> login(@RequestBody LoginRequestDto request,
			HttpServletRequest httpRequest) {
		LoginResponseDto response = loginService.login(request, httpRequest);

		return ResponseEntity.ok(ApiResponse.success("Se inició sesión", response));
	}
}
