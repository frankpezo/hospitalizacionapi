package com.hospitalizacionapi.hospitalizacionapi.service.login;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginResponseDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.login.LoginEntity;
import com.hospitalizacionapi.hospitalizacionapi.repository.LoginRepository;

@Service
public class LoginService {
	@Autowired
	private LoginRepository loginRepository;

	// Convertir texto plano a MD5 y la contraseña a UPPERCASE
	private String md5(String input) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			byte[] bytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
			StringBuilder sb = new StringBuilder();
			for (byte b : bytes)
				sb.append(String.format("%02x", b));
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("Error al hashear contraseña", e);
		}
	}

	public LoginResponseDto login(LoginRequestDto request) {
		LoginEntity login = loginRepository
				.findByLogin(request.getLogin())
				.orElseThrow(() -> new RuntimeException("Usuario no existe"));

		String requestPasswd = request.getPasswd() == null ? "" : request.getPasswd().trim();
		String storedPasswd = login.getPasswd() == null ? "" : login.getPasswd().trim();
		String normalizedRequestPasswd = requestPasswd.toUpperCase(Locale.ROOT);
		String hashedRequestPasswd = md5(normalizedRequestPasswd);
		boolean passwordMatches = storedPasswd.equalsIgnoreCase(hashedRequestPasswd);

		// Si la contraseña no coincide
		if (!passwordMatches) {
			throw new RuntimeException("Contraseña incorrecta");
		}

		return new LoginResponseDto(
				login.getIdPersonal(),
				login.getLogin(),
				"Login éxitoso"

		);
	}
}
