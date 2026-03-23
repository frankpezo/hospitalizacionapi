package com.hospitalizacionapi.hospitalizacionapi.service.login;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginRequestDto;
import com.hospitalizacionapi.hospitalizacionapi.dto.login.LoginResponseDto;
import com.hospitalizacionapi.hospitalizacionapi.entity.login.LoginEntity;
import com.hospitalizacionapi.hospitalizacionapi.exception.LoginFailedException;
import com.hospitalizacionapi.hospitalizacionapi.repository.LoginRepository;

@Service
public class LoginService {
	@Autowired
	private LoginRepository loginRepository;

	@Autowired
	private JdbcTemplate jdbcTemplate;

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

	public LoginResponseDto login(LoginRequestDto request, HttpServletRequest httpRequest) {
		LoginEntity login = loginRepository
				.findByLogin(request.getLogin())
				.orElseThrow(() -> new LoginFailedException("No se pudo iniciar sesión"));

		String requestPasswd = request.getPasswd() == null ? "" : request.getPasswd().trim();
		String storedPasswd = login.getPasswd() == null ? "" : login.getPasswd().trim();
		String normalizedRequestPasswd = requestPasswd.toUpperCase(Locale.ROOT);
		String hashedRequestPasswd = md5(normalizedRequestPasswd);
		boolean passwordMatches = storedPasswd.equalsIgnoreCase(hashedRequestPasswd);

		// Si la contraseña no coincide
		if (!passwordMatches) {
			throw new LoginFailedException("No se pudo iniciar sesión");
		}

		HttpSession session = httpRequest.getSession(true);
		session.setMaxInactiveInterval(604800);
		String sessionId = session.getId();
		String ip = httpRequest.getRemoteAddr();

		// Guardar contexto de usuario en sesión para acceso en filtros e interceptores
		session.setAttribute("ID_PERSONAL", login.getIdPersonal());
		session.setAttribute("LOGIN", login.getLogin());

		saveOrUpdateSesion(login.getIdPersonal(), sessionId, ip, "");

		return new LoginResponseDto(
				login.getIdPersonal(),
				login.getLogin()

		);
	}

	private void saveOrUpdateSesion(String idPersonal, String idSession, String ip, String idJsp) {
		Integer existing = jdbcTemplate.queryForObject(
				"select count(*) from sessiones where id_session = ? and id_personal = ?",
				Integer.class,
				idSession,
				idPersonal);

		if (existing != null && existing > 0) {
			jdbcTemplate.update(
					"update sessiones set dt_acceso = sysdate, id_jsp = ? where id_personal = ? and id_session = ?",
					idJsp,
					idPersonal,
					idSession);
			return;
		}

		jdbcTemplate.update(
				"insert into sessiones (id_personal, id_session, dt_ingreso, dt_acceso, ip, id_jsp) values (?, ?, sysdate, sysdate, ?, ?)",
				idPersonal,
				idSession,
				ip,
				idJsp);
	}
}
