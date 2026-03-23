package com.hospitalizacionapi.hospitalizacionapi.controller.login;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalizacionapi.hospitalizacionapi.dto.common.ApiResponse;
import com.hospitalizacionapi.hospitalizacionapi.dto.login.AuthMeResponseDto;
import com.hospitalizacionapi.hospitalizacionapi.service.access.AccessService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	private final AccessService accessService;
	
	public AuthController(AccessService accessService) {
		this.accessService = accessService;
	}
	
	@GetMapping("/me")
	public ResponseEntity<ApiResponse<AuthMeResponseDto>>me(@RequestHeader("X-AREA-ID") String idArea, HttpServletRequest request){
		HttpSession session = request.getSession(false);
		if(session == null) {
				return ResponseEntity.status(401).body(ApiResponse.error("Sesión no iniciada"));
				
		}
		
		String idPersonal = (String) session.getAttribute("ID_PERSONAL");
		String login = (String) session.getAttribute("LOGIN");
		
		if(idPersonal == null || idPersonal.isBlank()) {
			 return ResponseEntity.status(401).body(ApiResponse.error("Sesión inválida") );
		}
		
		List<Integer> accessIds = accessService.findAccessIds(idPersonal, idArea);
		AuthMeResponseDto dto = new AuthMeResponseDto(idPersonal, login, idArea, accessIds);
		
		return ResponseEntity.ok(ApiResponse.success("Contexto cargado", dto));
	}
	
	
}
