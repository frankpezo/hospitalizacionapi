package com.hospitalizacionapi.hospitalizacionapi.config.security;

import java.io.IOException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionAuthFilter extends OncePerRequestFilter {
	private final JdbcTemplate jdbcTemplate;

	public SessionAuthFilter(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		String uri = request.getRequestURI();
		return "OPTIONS".equalsIgnoreCase(request.getMethod())
				|| uri.equals("/api/login");
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		// Validar header X-AREA-ID
		String areaId = request.getHeader("X-AREA-ID");
		if (areaId == null || areaId.isBlank()) {
			response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			response.setContentType("application/json");
			response.getWriter().write(
					"{\"success\":false,\"message\":\"Debe enviar el header X-AREA-ID para acceder a este recurso\"}");
			return;
		}

		HttpSession session = request.getSession(false);

		String idPersonal = (String) session.getAttribute("ID_PERSONAL");
		if (idPersonal == null || idPersonal.isBlank()) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Sesión inválida");
			return;
		}

		Integer count = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM sessiones WHERE id_session = ? AND id_personal = ?",
				Integer.class,
				session.getId(),
				idPersonal);

		if (count == null || count == 0) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Sesión no válida ");
			return;
		}

		jdbcTemplate.update(
				"UPDATE sessiones SET dt_acceso = sysdate WHERE id_session= ? AND id_personal=?",
				session.getId(),
				idPersonal);
		chain.doFilter(request, response);
	}
}
